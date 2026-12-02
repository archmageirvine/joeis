package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107802 a(1) = prime(2), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107802 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107802() {
    super(1, 2, true);
  }
}
