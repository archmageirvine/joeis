package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107813 a(1) = prime(13), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107813 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107813() {
    super(1, 13, true);
  }
}
