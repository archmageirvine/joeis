package irvine.oeis.a005;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000122;

/**
 * A005951 Theta series of P_{9a} packing.
 * @author Gregory Morse
 */
public class A005951 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mTheta;
  private final int mStep;
  private long mN = -1;

  // Construction A (Leech and Sloane, Sect. 2.6). For each codeword
  // at distance w from the chosen center, w coordinates are odd and
  // all others even. Arguments after step are (distance, multiplicity).
  protected A005951(final int dimension, final int step, final int... distribution) {
    mStep = step;
    final Series<Z> all = Series.toZ(Series.create((DirectSequence) new A000122()));
    final Series<Z> even = RING.substitute(all, 4);
    final Series<Z> odd = RING.subtract(all, even);
    Series<Z> theta = RING.pow(even, dimension);
    for (int k = 0; k < distribution.length; k += 2) {
      final int w = distribution[k];
      final Series<Z> term = RING.multiply(RING.pow(odd, w), RING.pow(even, dimension - w));
      theta = RING.add(theta, RING.multiply(term, Z.valueOf(distribution[k + 1])));
    }
    mTheta = theta;
  }

  /** Construct the sequence. */
  public A005951() {
    this(9, 1, 4, 18, 9, 1);
  }

  @Override
  public Z next() {
    return mTheta.coeff(++mN * mStep);
  }
}
