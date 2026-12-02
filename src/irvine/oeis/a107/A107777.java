package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107777 a(1)=6, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107777 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107777() {
    super(1, 6, false);
  }
}
