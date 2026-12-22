package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A321801 Delete all consecutive identical decimal digits of n; write 0 if all digits disappear.
 * @author Gregory Morse
 */
public class A321801 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A321801() {
    super(true, false, Z.ZERO);
  }
}
