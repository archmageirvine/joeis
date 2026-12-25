package irvine.oeis.a244;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.GammaStationaryPoint;

/**
 * A244619 Decimal expansion of 'theta', the unique positive root of the equation polygamma(x) = log(Pi), where polygamma(x) gives gamma'(x)/gamma(x), that is the logarithmic derivative of the gamma function.
 * @author Gregory Morse
 */
public class A244619 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A244619() {
    super(1, GammaStationaryPoint.positiveLevel(CR.PI.log()));
  }
}
