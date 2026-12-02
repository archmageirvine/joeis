package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107804 a(1) = prime(4), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107804 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107804() {
    super(1, 4, true);
  }
}
