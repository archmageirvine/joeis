package irvine.oeis.a242;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A242705 Lexicographically earliest sequence of distinct positive integers such that for any n&gt;0 the number of ones in the binary representation of n divides a(n).
 * @author Gregory Morse
 */
public class A242705 extends LeastUnusedPositiveSequence {

  private int mN;

  @Override
  protected int select() {
    return leastUnusedMultiple(Integer.bitCount(++mN));
  }
}
