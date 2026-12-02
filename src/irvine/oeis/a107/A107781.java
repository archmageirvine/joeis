package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107781 a(1)=10, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107781 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107781() {
    super(1, 10, false);
  }
}
