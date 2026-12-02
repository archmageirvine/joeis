package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107776 a(1)=5, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107776 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107776() {
    super(1, 5, false);
  }
}
