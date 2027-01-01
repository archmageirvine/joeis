package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A179326 L.g.f.: G(x) = x*exp( Sum_{n&gt;=1} G(G(x)^n)/n ) where G(x) = x*exp(Sum_{n&gt;=1} a(n)*x^n/n).
 * @author Gregory Morse
 */
public class A179326 extends AbstractSequence {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>();
  private final Sequence mSeq;

  protected A179326(final int offset, final Sequence seq) {
    super(offset);
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A179326() {
    this(1, new A179325());
  }

  @Override
  public Z next() {
    if (mA.isEmpty()) {
      mA.add(mSeq.next());
    }
    mA.add(mSeq.next());
    final Series<Z> f = RING.create(mA);
    return RING.divide(RING.diff(f), f).coeff(mA.size() - 2);
  }
}
