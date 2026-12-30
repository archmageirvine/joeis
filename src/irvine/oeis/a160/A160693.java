package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A160693 Numerator of the 2n-th raw moment for distribution of distances between two points picked at random in the interior of a unit cube.
 * @author Gregory Morse
 */
public class A160693 extends RationalLambdaSequence {

  // Cube the e.g.f. of the even moments of one coordinate difference.
  private static Series<Q> moments() {
    return SeriesRing.SQ.pow(new AbstractInfiniteSeries<Q>() {
      @Override
      public Q coeff(final long n) {
        return new Q(Z.ONE, Functions.FACTORIAL.z(n + 1).multiply(2 * n + 1));
      }
    }, 3);
  }

  private A160693(final Series<Q> moments) {
    super(0, n -> moments.coeff(n).multiply(Functions.FACTORIAL.z(n)));
  }

  /** Construct the sequence. */
  public A160693() {
    this(moments());
  }
}
