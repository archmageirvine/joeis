package irvine.oeis.a001;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.series.ShiftedAsymptotic;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001568 Related to 3-line Latin rectangles.
 * @author Gregory Morse
 */
public class A001568 extends Sequence1 {

  // After F. Chapoton, with x = 1/n.
  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final ShiftedAsymptotic mExpansion;
  private int mN = -1;

  /** Construct the sequence. */
  public A001568() {
    final Series<Z> a = RING.create(Z.ONE, Z.NEG_ONE);
    final Series<Z> b = RING.create(Z.ONE, Z.valueOf(-2));
    final Series<Z> c = RING.create(Z.ONE, Z.valueOf(-3));
    final Series<Z> d = RING.create(Z.ONE, Z.valueOf(-4));
    final Series<Z> p = RING.create(Z.ONE, Z.valueOf(-2), Z.TWO);
    final Series<Z> q = RING.multiply(a, RING.square(b));
    mExpansion = new ShiftedAsymptotic(Arrays.asList(
      RING.divide(RING.multiply(a, p), b),
      RING.shift(RING.divide(p, a), 1),
      RING.shift(RING.divide(RING.create(Z.ONE, Z.valueOf(-2), Z.valueOf(-2)), q), 3),
      RING.shift(RING.divide(RING.create(Z.TWO, Z.valueOf(-10), Z.SIX), RING.multiply(q, c)), 4),
      RING.shift(RING.divide(RING.coerce(-4), RING.multiply(RING.square(b), RING.multiply(c, d))), 6)));
  }

  @Override
  public Z next() {
    return mExpansion.next().multiply(Functions.FACTORIAL.z(++mN)).toZ();
  }
}
