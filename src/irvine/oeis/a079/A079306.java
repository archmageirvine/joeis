package irvine.oeis.a079;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006024;

/**
 * A079306 Number of n-node labeled mating graphs whose complements are connected.
 * @author Gregory Morse
 */
public class A079306 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mDerivative;
  private int mN = -1;

  /**
   * Construct the sequence for a given class of mating graphs.
   * @param graphs counts of all labeled graphs in the class, starting at order zero
   */
  protected A079306(final Sequence graphs) {
    // Twins must lie in the same complement component, so take the logarithm of the EGF.
    final Series<Q> all = Series.createEgf(graphs);
    mDerivative = RING.divide(RING.diff(all), all);
  }

  /** Construct the sequence. */
  public A079306() {
    this(new A006024());
  }

  @Override
  public Z next() {
    return mDerivative.coeff(++mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
