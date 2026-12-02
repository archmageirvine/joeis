package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107773 a(1)=2, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107773 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107773() {
    super(1, 2, false);
  }
}
