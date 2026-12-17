package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EtaProductSequence;

/**
 * Theta series expressed as a sum of powers of theta_3 and Delta_8.
 * @author Gregory Morse
 */
public class UnimodularThetaSequence extends Sequence0 {

  private final int[] mCoefficients;
  private final Sequence[] mTerms;

  /**
   * Construct the theta series.
   * @param dimension lattice dimension
   * @param coefficients coefficients of theta_3^(dimension-8k) Delta_8^k
   */
  public UnimodularThetaSequence(final int dimension, final int... coefficients) {
    mCoefficients = coefficients.clone();
    mTerms = new Sequence[coefficients.length];
    // Eta exponents at 1, 2, 4 are (-2,5,-2) for theta_3 and (8,-8,8) for Delta_8.
    for (int k = 0; k < mTerms.length; ++k) {
      final int power = dimension - 8 * k;
      final int e = 8 * k - 2 * power;
      mTerms[k] = new EtaProductSequence(0, "[1," + e + ";2," + (5 * power - 8 * k) + ";4," + e + "]", "0");
    }
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (int k = 0; k < mTerms.length; ++k) {
      sum = sum.add(mTerms[k].next().multiply(mCoefficients[k]));
    }
    return sum;
  }
}
