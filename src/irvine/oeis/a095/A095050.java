package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A095050 Numbers such that all ten digits are needed to write all positive divisors in decimal representation.
 * @author Gregory Morse
 */
public class A095050 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A095050() {
    super(1, 1, n -> DecimalDivisorFunctions.digitMask(Z.valueOf(n)) == 1023);
  }
}
