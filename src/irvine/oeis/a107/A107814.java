package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107814 a(1) = prime(14), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107814 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107814() {
    super(1, 14, true);
  }
}
