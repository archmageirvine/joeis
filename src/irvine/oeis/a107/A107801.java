package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107801 a(1) = prime(1), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107801 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107801() {
    super(1, 1, true);
  }
}
