package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107805 a(1) = prime(5), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107805 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107805() {
    super(1, 5, true);
  }
}
