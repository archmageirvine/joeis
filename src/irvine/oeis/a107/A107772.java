package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107772 a(1)=1, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107772 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107772() {
    super(1, 1, false);
  }
}
