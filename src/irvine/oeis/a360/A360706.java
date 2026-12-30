package irvine.oeis.a360;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A360706 a(n) is the least positive number not yet used such that its binary representation has either all or none of its 1-bits in common with the XOR of a(1) to a(n-1).
 * @author Gregory Morse
 */
public class A360706 extends GreedyAdjacentSequence {

  private int mXor = 1 ^ 2;

  /** Construct the sequence. */
  public A360706() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int common = mXor & k;
    if (common != 0 && common != k) {
      return false;
    }
    mXor ^= k;
    return true;
  }
}
