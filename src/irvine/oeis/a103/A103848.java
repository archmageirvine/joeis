package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A103848 Numbers k such that sum of even digits of k is less than sum of odd digits.
 * @author Gregory Morse
 */
public class A103848 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A103848() {
    super(1, 1, n -> DecimalDigitParity.sumDifference(Z.valueOf(n)) > 0);
  }
}
