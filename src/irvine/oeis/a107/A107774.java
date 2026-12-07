package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107774 a(1)=3, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107774 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107774() {
    super(1, 3, false);
  }
}
