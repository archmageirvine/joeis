package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A230354 Even numbers n such that digit sum of n = digit sum of largest odd divisor of n.
 * @author Gregory Morse
 */
public class A230354 extends FilterSequence {

  /** Construct the sequence. */
  public A230354() {
    super(1, new A005843(), n -> !n.isZero() && Functions.DIGIT_SUM.l(n) == Functions.DIGIT_SUM.l(n.shiftRight(n.getLowestSetBit())));
  }
}
