package irvine.oeis.a099;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A099506 a(1)=1; for n &gt; 1, a(n)=smallest m&gt;0 that has not appeared so far in the sequence such that m+a(n-1) is a multiple of n.
 * @author Gregory Morse
 */
public class A099506 extends LeastUnusedPositiveSequence {

  private int mN = 0;
  private int mLast = 0;

  @Override
  protected int select() {
    mLast = leastUnusedCongruent(-mLast, ++mN);
    return mLast;
  }
}
