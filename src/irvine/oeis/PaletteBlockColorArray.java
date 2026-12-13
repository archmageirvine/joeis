package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000166;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays in which edge-neighboring 2 by 2 blocks use different color sets.
 * @author Gregory Morse
 */
public class PaletteBlockColorArray extends UpperLeftTriangle {

  private static final class Labelled extends BlockProfileArray {
    Labelled(final int alphabet) {
      super(alphabet, Comparison.UNEQUAL_SCORE, Comparison.UNEQUAL_SCORE, true,
        (a, b, c, d, required) -> (1 << a) | (1 << b) | (1 << c) | (1 << d));
    }
  }

  private final Labelled[] mLabelled;
  private final Z[] mCoefficients;
  private final Z mDivisor;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param alphabet number of colors
   * @param canonical count only arrays introducing colors in row-major order
   */
  public PaletteBlockColorArray(final int alphabet, final boolean canonical) {
    super(1, 1, 1, -1);
    mLabelled = new Labelled[alphabet + 1];
    mCoefficients = new Z[alphabet + 1];
    final A000166 derangements = new A000166();
    mDivisor = canonical ? Functions.FACTORIAL.z(alphabet) : Z.ONE;
    // A permutation of colors fixes an array exactly when it fixes every
    // color used. Each orbit has one row-major first-occurrence labeling.
    for (int q = 1; q <= alphabet; ++q) {
      final Z coefficient = canonical ? Binomial.binomial(alphabet, q).multiply(derangements.a(alphabet - q))
        : q == alphabet ? Z.ONE : Z.ZERO;
      mCoefficients[q] = coefficient;
      if (q > 1 && !coefficient.isZero()) {
        mLabelled[q] = new Labelled(q);
      }
    }
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    // One color works only if there are no adjacent 2 by 2 blocks.
    Z sum = i == 1 && j == 1 ? mCoefficients[1] : Z.ZERO;
    for (int k = 2; k < mCoefficients.length; ++k) {
      if (mLabelled[k] != null) {
        sum = sum.add(mCoefficients[k].multiply(mLabelled[k].matrixElement(i, j)));
      }
    }
    return sum.divide(mDivisor);
  }
}
