package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107811 a(1) = prime(11), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107811 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107811() {
    super(1, 11, true);
  }
}
