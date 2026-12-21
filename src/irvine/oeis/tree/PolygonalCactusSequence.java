package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * Unlabeled cacti with a fixed polygon size, counted by polygons.
 * @author Gregory Morse
 */
public class PolygonalCactusSequence extends AbstractSequence {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mVertices = new ArrayList<>();
  private final Series<Z> mV = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mVertices.get((int) n);
    }
  };
  private final Series<Z> mPairs = RING.substitute(mV, 2);
  private final Series<Z> mBranch;
  private final EulerTransform mForest;
  private final Series<Z> mResult;
  private int mN;

  // Orbits of k decorated vertices under rotations and reflections.
  private Series<Z> polygon(final int k) {
    Series<Z> rotations = RING.zero();
    for (int d = 1; d <= k; ++d) {
      if (k % d == 0) {
        rotations = RING.add(rotations, RING.multiply(RING.pow(RING.substitute(mV, d), k / d), Functions.PHI.z(d)));
      }
    }
    final Series<Z> reflections = (k & 1) == 1
      ? RING.multiply(mV, RING.pow(mPairs, k / 2))
      : RING.divide(RING.multiply(RING.add(RING.square(mV), mPairs), RING.pow(mPairs, k / 2 - 1)), Z.TWO);
    return RING.divide(RING.add(RING.divide(rotations, Z.valueOf(k)), reflections), Z.TWO);
  }

  /**
   * Construct the sequence.
   * @param offset first polygon count, 0 or 1
   * @param k polygon size
   * @param rooted distinguish a vertex
   * @param limited allow at most two polygons at a vertex
   */
  public PolygonalCactusSequence(final int offset, final int k, final boolean rooted, final boolean limited) {
    super(offset);
    mN = offset - 1;
    mVertices.add(Z.ONE);
    // At an attachment vertex the other k-1 vertices are ordered up to reversal.
    final Series<Z> pal = RING.pow(mPairs, (k - 1) / 2);
    mBranch = RING.divide(RING.add(RING.pow(mV, k - 1), (k & 1) == 0 ? RING.multiply(mV, pal) : pal), Z.TWO);
    mForest = limited ? null : new EulerTransform(1, new LambdaSequence(1, n -> mBranch.coeff(n - 1)));
    final Series<Z> vertex = limited ? RING.divide(RING.add(RING.square(mV), mPairs), Z.TWO) : mV;
    // Unrooted = vertex-rooted + polygon-rooted - incidence-rooted.
    mResult = rooted ? vertex : RING.add(vertex, RING.shift(RING.subtract(polygon(k), RING.multiply(mV, mBranch)), 1));
  }

  @Override
  public Z next() {
    if (++mN > 0) {
      mVertices.add(mForest == null ? mBranch.coeff(mN - 1) : mForest.next());
    }
    return mResult.coeff(mN);
  }
}
