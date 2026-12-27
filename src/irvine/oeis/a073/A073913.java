package irvine.oeis.a073;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A073913 Number of staircase polygons on the square lattice with perimeter 2n and one (possibly rotated) staircase polygonal hole.
 * @author Sean A. Irvine
 */
public class A073913 extends AbstractSequence {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mGf;
  private int mN = 7;

  /** Construct the sequence. */
  public A073913() {
    super(8);
    final Series<Q> d = RING.sqrt(Polynomial.create(Q.ONE, new Q(-4)));
    final Series<Q> f1 = RING.divide(Polynomial.create(Q.ONE, new Q(-8), new Q(16), new Q(-4)), Polynomial.create(Q.ONE, new Q(-4)));
    final Series<Q> f2 = RING.divide(Polynomial.create(Q.ONE, new Q(-6), new Q(6)), d);
    // With s = sqrt(3+4x), sqrt((2+s)/2) +/- sqrt((2-s)/2) = sqrt(2 +/- d).
    // This combines the two irrational summands into an integral series.
    final Series<Q> u = RING.subtract(Polynomial.create(Q.THREE, new Q(-8), Q.TWO), RING.multiply(RING.add(Polynomial.create(Q.TWO), d), Polynomial.create(Q.ONE, new Q(-2))));
    final Series<Q> v = RING.sqrt(RING.subtract(RING.divide(Polynomial.create(Q.TWO), d), RING.one()));
    mGf = RING.subtract(RING.subtract(f2, f1), RING.divide(RING.multiply(u, v), d));
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).divide(4).toZ();
  }
}
