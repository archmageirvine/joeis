package irvine.oeis.a375;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A375758 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, the initial digit of n divides a(n).
 * @author Gregory Morse
 */
public class A375758 extends LeastUnusedPositiveSequence {

  private long mN = 0;

  @Override
  protected int select() {
    long d = ++mN;
    while (d >= 10) {
      d /= 10;
    }
    return leastUnusedMultiple((int) d);
  }
}
