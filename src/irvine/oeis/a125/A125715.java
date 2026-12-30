package irvine.oeis.a125;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A125715 a(1)=1. a(n) = the smallest positive integer not occurring earlier in the sequence such that (sum{k=1 to n-1} a(k)) is congruent to a(n) (mod n).
 * @author Gregory Morse
 */
public class A125715 extends LeastUnusedPositiveSequence {

  private int mN = 0;
  private long mSum = 0;

  @Override
  protected int select() {
    ++mN;
    final int t = leastUnusedCongruent(mSum, mN);
    mSum += t;
    return t;
  }
}
