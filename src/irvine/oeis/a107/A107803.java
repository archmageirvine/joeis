package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107803 a(1) = prime(3), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107803 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107803() {
    super(1, 3, true);
  }
}
