package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107353 a(0)=0, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107353 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107353() {
    super(0, 0, false);
  }
}
