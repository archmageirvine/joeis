package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultiplicitySequence;

/**
 * A321797 Delete the decimal digits of n that appear exactly once; write 0 if all digits disappear.
 * @author Gregory Morse
 */
public class A321797 extends DigitMultiplicitySequence {

  /** Construct the sequence. */
  public A321797() {
    super(false, true, Z.ZERO);
  }
}
