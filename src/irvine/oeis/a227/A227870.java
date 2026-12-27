package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A227870 Numbers with equal number of even and odd digits.
 * @author Gregory Morse
 */
public class A227870 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A227870() {
    super(1, 1, n -> DecimalDigitParity.countDifference(Z.valueOf(n)) == 0);
  }
}
