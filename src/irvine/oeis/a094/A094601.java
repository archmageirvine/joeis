package irvine.oeis.a094;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A094601 G.f. satisfies: A(x) = F(x*A(x)), where F(x) is the g.f. of A094600.
 * @author Gregory Morse
 */
public class A094601 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>();
  private final A094600 mSeq = new A094600();

  @Override
  public Z next() {
    mA.add(mSeq.next());
    final int k = mA.size();
    return RING.pow(RING.create(mA), k).coeff(k - 1).divide(k);
  }
}
