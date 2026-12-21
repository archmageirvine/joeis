package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A321803 Keep only consecutive identical decimal digits of n; write 0 if all digits disappear.
 * @author Gregory Morse
 */
public class A321803 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A321803() {
    super(true, true, Z.ZERO);
  }
}
