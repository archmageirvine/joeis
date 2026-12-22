package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A320485 Keep just the digits of n that appear exactly once; write -1 if all digits disappear.
 * @author Gregory Morse
 */
public class A320485 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A320485() {
    super(false, false, Z.NEG_ONE);
  }
}
