package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Greedy integer series and their convolution powers under coefficient bounds.
 * @author Gregory Morse
 */
public class GreedyConvolutionPower extends Sequence0 {
  private final int mOrder;
  private final int mGrowth;
  private final boolean mRootTerms;
  private final List<List<Z>> mCoefficients = new ArrayList<>();

  /**
   * Choose the power and the coefficient bound.
   * @param order convolution exponent
   * @param growth upper-bound multiplier, or zero to use residues after the linear coefficient
   * @param rootTerms true to generate the root instead of its power
   */
  protected GreedyConvolutionPower(final int order, final int growth, final boolean rootTerms) {
    mOrder = order;
    mGrowth = growth;
    mRootTerms = rootTerms;
    for (int k = 0; k <= order; ++k) {
      mCoefficients.add(new ArrayList<>());
    }
  }

  @Override
  public Z next() {
    final List<Z> root = mCoefficients.get(1);
    final int n = root.size();
    if (n == 0) {
      for (final List<Z> row : mCoefficients) {
        row.add(Z.ONE);
      }
      return Z.ONE;
    }
    // At first take the unknown root coefficient to be zero. In the kth
    // power, replacing it by a adds exactly k*a to the new coefficient.
    final Z[] column = new Z[mOrder + 1];
    column[1] = Z.ZERO;
    for (int k = 2; k <= mOrder; ++k) {
      final List<Z> previous = mCoefficients.get(k - 1);
      Z total = column[k - 1];
      for (int j = 1; j < n; ++j) {
        total = total.add(root.get(j).multiply(previous.get(n - j)));
      }
      column[k] = total;
    }
    final Z divisor = Z.valueOf(mOrder);
    final Z known = column[mOrder];
    final Z value;
    if (mGrowth != 0) {
      final Z upper = mCoefficients.get(mOrder).get(n - 1).multiply(mGrowth);
      value = upper.subtract(upper.subtract(known).mod(divisor));
    } else {
      value = n == 1 ? divisor : known.mod(divisor);
    }
    final Z term = value.subtract(known).divide(mOrder);
    for (int k = 1; k <= mOrder; ++k) {
      mCoefficients.get(k).add(column[k].add(term.multiply(k)));
    }
    return mRootTerms ? term : value;
  }
}
