package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.math.zi.GaussianUnits;
import irvine.oeis.LambdaSequence;

/**
 * A227334 Exponent of the group of the Gaussian integers in a reduced system modulo n.
 * @author Gregory Morse
 */
public class A227334 extends LambdaSequence {

  /** Construct the sequence. */
  public A227334() {
    super(1, n -> GaussianUnits.exponent(Z.valueOf(n)));
  }
}
