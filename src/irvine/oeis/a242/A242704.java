package irvine.oeis.a242;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A242704 Lexicographically earliest sequence of distinct positive integers such that for any n&gt;0 the number of ones in the binary representation of a(n) divides a(n+1).
 * @author Gregory Morse
 */
public class A242704 extends LeastUnusedPositiveSequence {

  private int mLast = 1;

  @Override
  protected int select() {
    return mLast = leastUnusedMultiple(Integer.bitCount(mLast));
  }
}
