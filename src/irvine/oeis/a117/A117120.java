package irvine.oeis.a117;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A117120 a(1)=1. a(n) is smallest positive integer not occurring earlier in the sequence where a(n) is congruent to -1 (mod a(n-1)).
 * @author Gregory Morse
 */
public class A117120 extends LeastUnusedPositiveSequence {

  private int mLast = 1;

  @Override
  protected int select() {
    mLast = leastUnusedCongruent(-1, mLast);
    return mLast;
  }
}
