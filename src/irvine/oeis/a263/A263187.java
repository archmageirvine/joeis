package irvine.oeis.a263;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A263187 G.f. B(x) satisfies: B( x - x*A(x) ) = x such that A( x - A(x)*B(x) ) = x, where A(x) is the g.f. of A263186.
 * @author Gregory Morse
 */
public class A263187 extends Sequence1 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO));
  private final A263186 mSeq = new A263186();

  @Override
  public Z next() {
    mA.add(mSeq.next());
    final Series<Z> g = RING.shift(RING.create(mA), 1);
    return RING.reversion(RING.subtract(RING.x(), g)).coeff(mA.size() - 1);
  }
}
