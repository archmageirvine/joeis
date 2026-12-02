package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107775 a(1)=4, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107775 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107775() {
    super(1, 4, false);
  }
}
