package padroescomportamentais.searchfilter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class QueryParser {

    private static final Pattern TERM = Pattern.compile("(\\w+)([:<>])(.+)");

    private String[] tokens;
    private int position;

    private QueryParser(String query) {
        this.tokens = query.trim().split("\\s+");
    }

    public static Expression parse(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("Empty query");
        }
        QueryParser parser = new QueryParser(query);
        Expression expression = parser.parseOr();
        if (parser.hasNext()) {
            throw new IllegalArgumentException("Unexpected token: " + parser.tokens[parser.position]);
        }
        return expression;
    }

    private Expression parseOr() {
        Expression left = parseAnd();
        while (match("OR")) {
            left = new OrExpression(left, parseAnd());
        }
        return left;
    }

    private Expression parseAnd() {
        Expression left = parseNot();
        while (hasNext() && !peek("OR")) {
            match("AND");
            left = new AndExpression(left, parseNot());
        }
        return left;
    }

    private Expression parseNot() {
        if (match("NOT")) {
            return new NotExpression(parseNot());
        }
        return parseTerm();
    }

    private Expression parseTerm() {
        if (!hasNext()) {
            throw new IllegalArgumentException("Unexpected end of query");
        }
        String token = tokens[position++];
        Matcher matcher = TERM.matcher(token);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid term: " + token);
        }
        String field = matcher.group(1);
        String operator = matcher.group(2);
        String value = matcher.group(3);
        switch (operator) {
            case ">":
                return new GreaterThanExpression(field, Integer.parseInt(value));
            case "<":
                return new LessThanExpression(field, Integer.parseInt(value));
            default:
                return new EqualsExpression(field, value);
        }
    }

    private boolean hasNext() {
        return position < tokens.length;
    }

    private boolean peek(String keyword) {
        return hasNext() && tokens[position].equalsIgnoreCase(keyword);
    }

    private boolean match(String keyword) {
        if (peek(keyword)) {
            position++;
            return true;
        }
        return false;
    }
}
