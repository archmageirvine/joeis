package irvine.oeis.a278;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A278649 Lexicographically earliest sequence of distinct terms such that, for any n&gt;0, a(n+1) has a digit that divides a(n) and a(n) has a digit that divides a(n+1).
 * @author Gregory Morse
 */
public class A278649 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A278649() {
    super(10);
  }

  private static boolean divides(final int digits, final int n) {
    for (int d = digits; d != 0; d /= 10) {
      if (d % 10 != 0 && n % (d % 10) == 0) {
        return true;
      }
    }
    return false;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return divides(last, k) && divides(k, last);
  }
}
