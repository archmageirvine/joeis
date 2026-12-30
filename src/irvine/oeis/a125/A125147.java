package irvine.oeis.a125;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A125147 a(0)=1; for n &gt;= 1, a(n) is the smallest positive integer not occurring earlier in the sequence such that Sum_{k=0..n} a(k) is a multiple of n.
 * @author Gregory Morse
 */
public class A125147 extends LeastUnusedPositiveSequence {

  private int mN = -1;
  private long mSum = 0;

  /** Construct the sequence. */
  public A125147() {
    setOffset(0);
  }

  @Override
  protected int select() {
    final int k = ++mN == 0 ? 1 : leastUnusedCongruent(-mSum, mN);
    mSum = Math.addExact(mSum, k);
    return k;
  }
}
