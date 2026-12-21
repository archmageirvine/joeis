package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A321802 Delete all consecutive identical decimal digits of n; write -1 if all digits disappear.
 * @author Gregory Morse
 */
public class A321802 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A321802() {
    super(true, false, Z.NEG_ONE);
  }
}
