package irvine.oeis.a107;

import irvine.oeis.CommonDigitGreedyPermutation;

/**
 * A107778 a(1)=7, a(n) = smallest integer not previously used which contains a digit from a(n-1).
 * @author Gregory Morse
 */
public class A107778 extends CommonDigitGreedyPermutation {

  /** Construct the sequence. */
  public A107778() {
    super(1, 7, false);
  }
}
