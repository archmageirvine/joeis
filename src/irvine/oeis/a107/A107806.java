package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107806 a(1) = prime(6), for n &gt;= 2, a(n) is the smallest prime not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107806 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107806() {
    super(1, 6, true);
  }
}
