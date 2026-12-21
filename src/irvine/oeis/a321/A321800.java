package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A321800 Delete the decimal digits of n that appear exactly once; write -1 if all digits disappear.
 * @author Gregory Morse
 */
public class A321800 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A321800() {
    super(false, true, Z.NEG_ONE);
  }
}
