package irvine.oeis.a380;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a287.A287891;

/**
 * A380634 Number of unlabeled 2,3 cacti (triangular cacti with bridges) with n triangles and every node contained in exactly one triangle.
 * @author Gregory Morse
 */
public class A380634 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mCounts;
  private int mN = -1;

  /** Construct the sequence. */
  public A380634() {
    this(false);
  }

  /** Construct with an optional distinguished triangle. */
  protected A380634(final boolean rooted) {
    final DirectSequence seq = DirectSequence.create(new A287891());
    final Series<Z> p = new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return n < 0 ? Z.ZERO : seq.a(n);
      }
    };
    // Burnside's lemma on the three vertices of a distinguished triangle.
    final Series<Z> cube = RING.pow(p, 3);
    final Series<Z> pair = RING.multiply(p, RING.substitute(p, 2));
    final Series<Z> rotations = RING.add(cube, RING.multiply(RING.substitute(p, 3), Z.TWO));
    final Series<Z> triangles = RING.shift(RING.divide(RING.add(rotations, RING.multiply(pair, Z.THREE)), Z.SIX), 1);
    if (rooted) {
      mCounts = triangles;
    } else {
      // Remove the root by subtracting unordered pairs of distinct planted branches.
      final Series<Z> branch = RING.shift(RING.divide(RING.add(cube, pair), Z.TWO), 1);
      final Series<Z> bridges = RING.divide(RING.subtract(RING.square(branch), RING.substitute(branch, 2)), Z.TWO);
      mCounts = RING.subtract(RING.add(RING.one(), triangles), bridges);
    }
  }

  @Override
  public Z next() {
    return mCounts.coeff(++mN);
  }
}
