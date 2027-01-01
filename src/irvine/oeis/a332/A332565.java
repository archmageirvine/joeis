package irvine.oeis.a332;



/**
 * A332565 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, a(n) and a(n+1) have no common term in their Zeckendorf representations.
 * @author Gregory Morse
 */
public class A332565 extends A332022 {

  /** Construct the sequence. */
  public A332565() {
    super(0);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return n == 0 || bits(term(n - 1)).and(bits(k)).isZero();
  }
}
