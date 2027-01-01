package irvine.oeis.a184;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A184507 G.f. satisfies: A(x) = B(x/A(x)), where B(x) is the g.f. of A184506.
 * @author Gregory Morse
 */
public class A184507 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();
  private final Sequence mSeq;
  private final boolean mDivide;

  protected A184507(final Sequence seq, final boolean divide) {
    mSeq = seq;
    mDivide = divide;
  }

  /** Construct the sequence. */
  public A184507() {
    this(new A184506(), true);
  }

  @Override
  public Z next() {
    mB.add(mSeq.next());
    final Series<Z> f = RING.create(mA.isEmpty() ? List.of(Z.ONE) : mA);
    final Series<Z> arg = mDivide ? RING.divide(RING.x(), f) : RING.shift(f, 1);
    final Z c = RING.substitute(RING.create(mB), arg).coeff(mA.size());
    mA.add(c);
    return c;
  }
}
