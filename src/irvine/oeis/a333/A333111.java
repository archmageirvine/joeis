package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A333111 a(n) is the least positive integer not used earlier such that n+1 and the sum of terms up to a(n) are coprime.
 * @author Gregory Morse
 */
public class A333111 extends GreedyAdjacentSequence {

  private long mSum = 4;

  /** Construct the sequence. */
  public A333111() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (Functions.GCD.l(mSum + k, n + 1L) != 1) {
      return false;
    }
    mSum += k;
    return true;
  }
}
