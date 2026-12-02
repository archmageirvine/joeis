package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107812 a(1) = prime(12), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107812 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107812() {
    super(1, 12, true);
  }
}
