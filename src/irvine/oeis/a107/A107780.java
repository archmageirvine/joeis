package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107780 a(1)=9, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107780 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107780() {
    super(1, 9, false);
  }
}
