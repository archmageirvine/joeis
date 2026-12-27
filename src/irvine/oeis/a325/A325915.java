package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000009;
import irvine.oeis.gf.GfSequence;

/**
 * A325915 Total number of colors used in all colored integer partitions of n where all colors from an initial interval of the color palette are used and parts differ by size or by color.
 * @author Gregory Morse
 */
public class A325915 extends Sequence0 {

  private final Sequence mCounts = new GfSequence(0, gf());

  private static Series<Q> gf() {
    // Each used color carries a nonempty partition into distinct parts.
    final SeriesRing<Q> ring = SeriesRing.SQ;
    final Series<Q> nonempty = ring.subtract(Series.create(new A000009()), ring.one());
    return ring.divide(nonempty, ring.square(ring.subtract(ring.one(), nonempty)));
  }

  @Override
  public Z next() {
    return mCounts.next();
  }
}
