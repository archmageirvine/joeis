package irvine.oeis.a332;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.graph.CactusPolygons;
import irvine.oeis.transform.EulerTransform;

/**
 * A332650 Number of polygonal cacti on 2n-1 unlabeled nodes with every polygon having an odd prime number of edges.
 * @author Gregory Morse
 */
public class A332650 extends EulerTransform {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Fast mPrime = new Fast();
  private final int mStep;
  private boolean mEmpty;
  private final Series<Z> mRooted = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return n == 0 ? Z.ONE : mBs.get(Math.toIntExact(n));
    }
  };
  private final Series<Z> mPairs = RING.substitute(mRooted, 2);
  private final List<Series<Z>> mBlocks = new ArrayList<>();
  private final List<Series<Z>> mCorrections = new ArrayList<>();

  /** Construct the sequence. */
  public A332650() {
    this(true);
  }

  /** Count odd prime polygons, or all even polygons of size at least four. */
  protected A332650(final boolean oddPrime) {
    super(oddPrime ? 1 : 0, 1L);
    mStep = oddPrime ? 2 : 1;
    mEmpty = !oddPrime;
  }

  @Override
  protected Z advance() {
    // A k-gon adds k-1 new vertices. For odd primes count pairs of new vertices.
    final int k = mStep * mN + 1;
    if (mStep == 2 ? mPrime.isPrime(k) : k >= 4 && (k & 1) == 0) {
      final Series<Z> pairs = RING.pow(mPairs, (k - 1) / 2);
      final Series<Z> reflected = (k & 1) == 0 ? RING.multiply(mRooted, pairs) : pairs;
      mBlocks.add(RING.add(RING.pow(mRooted, k - 1), reflected));
      mCorrections.add(CactusPolygons.correction(mRooted, k));
    } else {
      mBlocks.add(RING.zero());
      mCorrections.add(RING.zero());
    }
    return sum(mBlocks).divide2();
  }

  private Z sum(final List<Series<Z>> terms) {
    Z sum = Z.ZERO;
    for (int j = 0; j < mN; ++j) {
      sum = sum.add(terms.get(j).coeff(mN - 1 - j));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    return super.next().add(sum(mCorrections));
  }
}
