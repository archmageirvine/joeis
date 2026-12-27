package irvine.math.series;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.SequenceFactory;
import irvine.oeis.UnimplementedException;

/**
 * Parse expressions defining formal power series in {@code x} into {@link Series}
 * objects using an abstract syntax tree (AST) and recursive descent.
 * @author Sean A. Irvine
 */
public class SeriesParser {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;

  private enum TokenType {
    NUMBER, VARIABLE, IDENT, OP, LPAREN, RPAREN, END
  }

  private static final Set<String> X_PREFIX_FUNCS =
    Set.of("cot", "csc", "csch", "coth");

  private static final class Token {
    final TokenType mType;
    final String mValue;

    private Token(final TokenType type, final String value) {
      mType = Objects.requireNonNull(type);
      mValue = Objects.requireNonNull(value);
    }

    @Override
    public String toString() {
      return String.format("Token(%s, \"%s\")", mType, mValue);
    }
  }

  private static final class Tokenizer {
    private static final Pattern TOKEN_PATTERN =  Pattern.compile("\\d+|[a-zA-Z][a-zA-Z0-9_]*|[+\\-*/^()]");

    private final String mInput;

    private Tokenizer(final String input) {
      mInput = input.replaceAll("\\s+", "");
    }

    public List<Token> tokenize() {
      final List<Token> tokens = new ArrayList<>();
      final Matcher matcher = TOKEN_PATTERN.matcher(mInput);
      while (matcher.find()) {
        final String match = matcher.group();
        if ("x".equals(match)) {
          tokens.add(new Token(TokenType.VARIABLE, match));
        } else if (match.matches("[+\\-*/^]")) {
          tokens.add(new Token(TokenType.OP, match));
        } else if ("(".equals(match)) {
          tokens.add(new Token(TokenType.LPAREN, match));
        } else if (")".equals(match)) {
          tokens.add(new Token(TokenType.RPAREN, match));
        } else if (match.matches("\\d+/\\d+|\\d+")) {
          tokens.add(new Token(TokenType.NUMBER, match));
        } else if (match.matches("[a-zA-Z][a-zA-Z0-9_]*")) {
          tokens.add(new Token(TokenType.IDENT, match));
        }
      }
      tokens.add(new Token(TokenType.END, ""));
      return tokens;
    }
  }

  // --- AST Nodes ---

  interface Expr {
  }

  static final class ConstExpr implements Expr {
    final Q mValue;

    ConstExpr(final Q value) {
      mValue = Objects.requireNonNull(value);
    }

    @Override
    public String toString() {
      return mValue.toString();
    }
  }

  static final class VarExpr implements Expr {
    @Override
    public String toString() {
      return "x";
    }
  }

  static final class UnaryExpr implements Expr {
    final String mOp;
    final Expr mOperand;

    UnaryExpr(final String op, final Expr operand) {
      mOp = Objects.requireNonNull(op);
      mOperand = Objects.requireNonNull(operand);
    }

    @Override
    public String toString() {
      return "(" + mOp + mOperand + ")";
    }
  }

  static final class BinaryExpr implements Expr {
    final String mOp;
    final Expr mLeft;
    final Expr mRight;

    BinaryExpr(final String op, final Expr left, final Expr right) {
      mOp = Objects.requireNonNull(op);
      mLeft = Objects.requireNonNull(left);
      mRight = Objects.requireNonNull(right);
    }

    @Override
    public String toString() {
      return "(" + mLeft + " " + mOp + " " + mRight + ")";
    }
  }

  static final class CallExpr implements Expr {
    final String mName;
    final Expr mArg;

    CallExpr(final String name, final Expr arg) {
      mName = Objects.requireNonNull(name);
      mArg = Objects.requireNonNull(arg);
    }

    @Override
    public String toString() {
      return mName + "(" + mArg + ")";
    }
  }

  // --- Recursive Descent Parser ---

  private List<Token> mTokens;
  private int mIndex;

  private Token peek() {
    return mTokens.get(mIndex);
  }

  private Token consume() {
    return mTokens.get(mIndex++);
  }

  private boolean match(final TokenType type, final String value) {
    final Token t = peek();
    return t.mType == type && t.mValue.equals(value);
  }

  private void expect(final TokenType type, final String value) {
    final Token t = peek();
    if (t.mType != type || (value != null && !t.mValue.equals(value))) {
      throw new IllegalArgumentException("Expected " + (value != null ? value : type) + " but found: " + t);
    }
    consume();
  }

  /**
   * Parse an expression into an AST.
   * @param expression expression
   * @return AST.
   */
  public Expr parseAst(final String expression) {
    mTokens = new Tokenizer(expression).tokenize();
    mIndex = 0;
    final Expr expr = parseExpression();
    if (peek().mType != TokenType.END) {
      throw new IllegalArgumentException("Unexpected trailing token: " + peek());
    }
    return expr;
  }

  private Expr parseExpression() {
    Expr expr = parseTerm();
    while (match(TokenType.OP, "+") || match(TokenType.OP, "-")) {
      final String op = consume().mValue;
      final Expr right = parseTerm();
      expr = new BinaryExpr(op, expr, right);
    }
    return expr;
  }

  private Expr parseTerm() {
    Expr expr = parseUnary();
    while (match(TokenType.OP, "*") || match(TokenType.OP, "/")) {
      final String op = consume().mValue;
      final Expr right = parseUnary();
      expr = new BinaryExpr(op, expr, right);
    }
    return expr;
  }

  private Expr parseUnary() {
    if (match(TokenType.OP, "-") || match(TokenType.OP, "+")) {
      final String op = consume().mValue;
      return new UnaryExpr(op, parseUnary());
    }
    return parsePower();
  }

  private Expr parsePower() {
    Expr base = parsePrimary();
    if (match(TokenType.OP, "^")) {
      consume(); // consume '^'
      final Expr exponent = parseUnary();
      base = new BinaryExpr("^", base, exponent);
    }
    return base;
  }

  private Expr parsePrimary() {
    final Token t = peek();
    switch (t.mType) {
      case NUMBER:
        consume();
        return new ConstExpr(new Q(t.mValue));
      case VARIABLE:
        consume();
        return new VarExpr();
      case IDENT:
        return parseCall();
      case LPAREN:
        consume(); // consume '('
        final Expr inner = parseExpression();
        expect(TokenType.RPAREN, ")");
        return inner;
      default:
        throw new IllegalArgumentException("Unexpected token: " + t);
    }
  }

  private Expr parseCall() {
    final String name = consume().mValue;
    final boolean hasParens = match(TokenType.LPAREN, "(");
    if (hasParens) {
      consume(); // consume '('
    }
    final Expr arg = parseExpression();
    if (hasParens) {
      expect(TokenType.RPAREN, ")");
    }
    return new CallExpr(name, arg);
  }

  // --- AST Evaluation into SeriesRing<Q> ---

  /**
   * Evaluation an expression into a rational series.
   * @param expr expression
   * @return rational series
   */
  public Series<Q> evaluate(final Expr expr) {
    if (expr instanceof ConstExpr) {
      return SQ.monomial(((ConstExpr) expr).mValue, 0);
    }
    if (expr instanceof VarExpr) {
      return SQ.x();
    }
    if (expr instanceof UnaryExpr) {
      final UnaryExpr u = (UnaryExpr) expr;
      final Series<Q> operand = evaluate(u.mOperand);
      if ("+".equals(u.mOp)) {
        return operand;
      }
      if ("-".equals(u.mOp)) {
        return SQ.negate(operand);
      }
      throw new IllegalArgumentException("Unsupported unary operator: " + u.mOp);
    }
    if (expr instanceof BinaryExpr) {
      final BinaryExpr b = (BinaryExpr) expr;
      switch (b.mOp) {
        case "+":
          return SQ.add(evaluate(b.mLeft), evaluate(b.mRight));
        case "-":
          return SQ.subtract(evaluate(b.mLeft), evaluate(b.mRight));
        case "*":
          if (b.mLeft instanceof VarExpr && b.mRight instanceof CallExpr) {
            final CallExpr call = (CallExpr) b.mRight;
            if (X_PREFIX_FUNCS.contains(call.mName)) {
              return evalCall("x" + call.mName, evaluate(call.mArg));
            }
          }
          return SQ.multiply(evaluate(b.mLeft), evaluate(b.mRight));
        case "/":
          return SQ.divide(evaluate(b.mLeft), evaluate(b.mRight));
        case "^":
          return evalPower(b.mLeft, b.mRight);
        default:
          throw new IllegalArgumentException("Unsupported binary operator: " + b.mOp);
      }
    }
    if (expr instanceof CallExpr) {
      final CallExpr c = (CallExpr) expr;
      return evalCall(c.mName, evaluate(c.mArg));
    }
    throw new IllegalArgumentException("Unsupported AST node: " + expr);
  }

  private Series<Q> evalPower(final Expr left, final Expr right) {
    final Series<Q> baseSeries = evaluate(left);
    if (right instanceof ConstExpr) {
      final Q exp = ((ConstExpr) right).mValue;
      return exp.isInteger()
        ? SQ.pow(baseSeries, exp.toZ().longValueExact())
        : SQ.powE(baseSeries, exp);
    }
    final Series<Q> expSeries = evaluate(right);
    // Treat as constant exponent if constant or if base doesn't have constant term 1
    if (expSeries.bound() == 0 || !Q.ONE.equals(baseSeries.coeff(0))) {
      final Q exp = expSeries.coeff(0);
      return exp.isInteger()
        ? SQ.pow(baseSeries, exp.toZ().longValueExact())
        : SQ.powE(baseSeries, exp);
    }
    return SQ.pow(baseSeries, expSeries);
  }

  private Series<Q> log(final Series<Q> arg) {
    if (Q.ONE.equals(arg.coeff(0))) {
      return SQ.integrate(SQ.divide(SQ.diff(arg), arg));
    }
    return SQ.substitute(RationalSeriesEnum.LOG1P.s(), SQ.subtract(arg, SQ.one()));
  }

  private Series<Q> evalCall(final String fname, final Series<Q> arg) {
    if (fname.matches("A[0-9]{6}")) {
      try {
        final Sequence seq = SequenceFactory.sequence(fname);
        final Series<Q> gfSeq = seq instanceof DirectSequence
          ? Series.create((DirectSequence) seq)
          : Series.create(seq);
        return SQ.substitute(gfSeq, arg);
      } catch (final UnimplementedException e) {
        throw new RuntimeException(e);
      }
    }

    switch (fname) {
      case "acosh":
        return log(SQ.add(arg, SQ.sqrt(SQ.subtract(SQ.square(arg), SQ.one()))));
      case "log":
        return log(arg);
      case "reversion":
        return SQ.reversion(arg);
      case "serlaplace":
        return SQ.laplace(arg);
      case "sqrt":
        return SQ.sqrt(arg);
      default:
        return RationalSeriesEnum.valueOf(fname.toUpperCase(Locale.ROOT)).s(arg);
    }
  }

  private Expr foldConstants(final Expr expr) {
    if (expr instanceof ConstExpr || expr instanceof VarExpr) {
      return expr;
    }
    if (expr instanceof UnaryExpr) {
      final UnaryExpr u = (UnaryExpr) expr;
      final Expr operand = foldConstants(u.mOperand);
      if (operand instanceof ConstExpr) {
        final Q value = ((ConstExpr) operand).mValue;
        if ("+".equals(u.mOp)) {
          return new ConstExpr(value);
        }
        if ("-".equals(u.mOp)) {
          return new ConstExpr(value.negate());
        }
      }
      return operand == u.mOperand ? u : new UnaryExpr(u.mOp, operand);
    }

    if (expr instanceof BinaryExpr) {
      final BinaryExpr b = (BinaryExpr) expr;
      final Expr left = foldConstants(b.mLeft);
      final Expr right = foldConstants(b.mRight);
      if (left instanceof ConstExpr && right instanceof ConstExpr) {
        final Q l = ((ConstExpr) left).mValue;
        final Q r = ((ConstExpr) right).mValue;
        final Q folded = tryFoldBinary(b.mOp, l, r);
        if (folded != null) {
          return new ConstExpr(folded);
        }
      }
      return left == b.mLeft && right == b.mRight ? b : new BinaryExpr(b.mOp, left, right);
    }
    if (expr instanceof CallExpr) {
      final CallExpr c = (CallExpr) expr;
      final Expr arg = foldConstants(c.mArg);
      if (arg instanceof ConstExpr) {
        final Q folded = evalIntegerFunction(c.mName.toLowerCase(Locale.ROOT), ((ConstExpr) arg).mValue);
        if (folded != null) {
          return new ConstExpr(folded);
        }
      }
      return arg == c.mArg ? c : new CallExpr(c.mName, arg);
    }
    return expr;
  }

  private static Q tryFoldBinary(final String op, final Q left, final Q right) {
    switch (op) {
      case "+":
        return left.add(right);
      case "-":
        return left.subtract(right);
      case "*":
        return left.multiply(right);
      case "/":
        // Leave division by zero to SeriesRing / runtime error reporting
        return right.signum() == 0 ? null : left.divide(right);
      case "^":
        if (right.isInteger()) {
          final long exp = right.toZ().longValueExact();
          if (exp >= 0 && exp <= Integer.MAX_VALUE) {
            return left.pow((int) exp);
          }
        }
        return null;
      default:
        return null;
    }
  }

  private Q evalIntegerFunction(final String name, final Q arg) {
    if (!arg.isInteger()) {
      return null; // Not a folded integer value; leave symbolic
    }
    final Z z = arg.toZ();
    switch (name) {
      case "factorial":
        return Q.valueOf(Functions.FACTORIAL.z(z));
      case "mu":
      case "mobius":
        return Q.valueOf(Functions.MOBIUS.z(z));
      case "phi":
        return Q.valueOf(Functions.PHI.z(z));
      case "prime":
        return Q.valueOf(Functions.PRIME.z(z));
      default:
        return null;
    }
  }

  Series<Q> parseExpression(final String expr) {
    return evaluate(foldConstants(parseAst(expr)));
  }

  /**
   * Parse the given expression into a {@link Series} object.
   * @param expression expression to parse
   * @return series
   */
  public static Series<Q> parse(final String expression) {
    return new SeriesParser().parseExpression(expression);
  }
}
