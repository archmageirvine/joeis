package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A321804 Keep only consecutive identical decimal digits of n; write -1 if all digits disappear.
 * @author Gregory Morse
 */
public class A321804 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A321804() {
    super(true, true, Z.NEG_ONE);
  }
}
