package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A104693 Numbers n such that in n^3, number of odd digits is larger than number of even digits.
 * @author Gregory Morse
 */
public class A104693 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A104693() {
    super(1, 1, n -> DecimalDigitParity.countDifference(Z.valueOf(n).pow(3)) > 0);
  }
}
