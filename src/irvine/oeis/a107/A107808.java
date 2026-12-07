package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107808 a(1) = prime(8), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107808 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107808() {
    super(1, 8, true);
  }
}
