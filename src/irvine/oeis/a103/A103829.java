package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A103829 Sum of even digits greater than sum of odd digits.
 * @author Gregory Morse
 */
public class A103829 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A103829() {
    super(1, 1, n -> DecimalDigitParity.sumDifference(Z.valueOf(n)) < 0);
  }
}
