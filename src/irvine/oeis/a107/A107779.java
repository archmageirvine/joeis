package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107779 a(1)=8, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107779 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107779() {
    super(1, 8, false);
  }
}
