package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.math.zi.GaussianUnits;
import irvine.oeis.LambdaSequence;

/**
 * A316506 a(n) is the rank of the multiplicative group of Gaussian integers modulo n.
 * @author Gregory Morse
 */
public class A316506 extends LambdaSequence {

  /** Construct the sequence. */
  public A316506() {
    super(1, n -> GaussianUnits.rank(Z.valueOf(n)));
  }
}
