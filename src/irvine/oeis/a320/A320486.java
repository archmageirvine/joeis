package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A320486 Keep just the digits of n that appear exactly once; write 0 if all digits disappear.
 * @author Gregory Morse
 */
public class A320486 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A320486() {
    super(false, false, Z.ZERO);
  }
}
