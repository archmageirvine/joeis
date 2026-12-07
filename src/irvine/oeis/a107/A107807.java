package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107807 a(1) = prime(7), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107807 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107807() {
    super(1, 7, true);
  }
}
