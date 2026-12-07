package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107809 a(1) = prime(9), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107809 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107809() {
    super(1, 9, true);
  }
}
