package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts subsets of collinear points in a cubical lattice grid.
 * @author Gregory Morse
 */
public class CollinearGridPointSets extends AbstractSequence {

  private final List<Z> mWeights = new ArrayList<>(List.of(Z.ZERO));
  private final int mDimension;
  private final int mPoints;
  private int mSide;

  /**
   * Construct the sequence.
   * @param offset index of the first term
   * @param shift side length minus index
   * @param dimension dimension of the grid
   * @param points size of the collinear subset
   */
  protected CollinearGridPointSets(final int offset, final int shift, final int dimension, final int points) {
    super(offset);
    mSide = offset + shift - 1;
    mDimension = dimension;
    mPoints = points;
  }

  private Z weight(final int q) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(q).divisors()) {
      final int length = d.intValueExact();
      final int mu = Functions.MOBIUS.i(q / length);
      if (mu != 0 && length >= mPoints - 1) {
        final Z term = Binomial.binomial(length - 1, mPoints - 2);
        sum = mu > 0 ? sum.add(term) : sum.subtract(term);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    final long n = ++mSide;
    final Z zeroDisplacement = Z.valueOf(n).pow(mDimension);
    Z total = Z.ZERO;
    for (int q = mPoints - 1; q < n; ++q) {
      while (mWeights.size() <= q) {
        mWeights.add(weight(mWeights.size()));
      }
      final Z weight = mWeights.get(q);
      if (!weight.isZero()) {
        final long t = (n - 1) / q;
        // Weighted sum of all displacements divisible by q in one coordinate.
        final long placements = n * (2 * t + 1) - q * t * (t + 1);
        total = total.add(Z.valueOf(placements).pow(mDimension).subtract(zeroDisplacement).multiply(weight));
      }
    }
    // Mobius inversion restricts the direction to primitive vectors.
    // Each displacement can be oriented in two ways.
    return total.divide2();
  }
}
