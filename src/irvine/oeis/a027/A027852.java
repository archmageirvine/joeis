package irvine.oeis.a027;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.a000.A000081;

/**
 * A027852 Number of connected functions on n points with a loop of length 2.
 * @author Sean A. Irvine
 */
public class A027852 extends A000081 {

  private final Series<Z> mGf;
  private int mN;

  /**
   * Construct the cycle of rooted trees by Burnside's lemma.
   * @param offset first index
   * @param length length of the cycle
   */
  protected A027852(final int offset, final int length) {
    setOffset(offset);
    mN = offset - 1;
    final SeriesRing<Z> ring = SeriesRing.SZ;
    final Series<Z> trees = rootedTrees();
    Series<Z> sum = ring.zero();
    for (final Z d : Jaguar.factor(length).divisors()) {
      final int k = d.intValueExact();
      sum = ring.add(sum, ring.multiply(ring.pow(ring.substitute(trees, k), length / k), Functions.PHI.z(d)));
    }
    mGf = ring.divide(sum, Z.valueOf(length));
  }

  /** Construct the sequence. */
  public A027852() {
    this(1, 2);
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN);
  }
}
