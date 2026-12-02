package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107810 a(1) = prime(10), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107810 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107810() {
    super(1, 10, true);
  }
}
