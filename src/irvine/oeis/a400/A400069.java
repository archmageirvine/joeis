package irvine.oeis.a400;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002895;
import irvine.oeis.gf.GfSequence;

/**
 * A400069 allocated for James Baker.
 * @author Sean A. Irvine
 */
public class A400069 extends GfSequence {

  private static final Series<Q> S = SeriesParser.parse("2*log(1-x^2) + (1/2)*log(1+6*x^2+25*x^4)");
  private static final Series<Q> T = SeriesParser.parse("x/(1-2*x+5*x^2)");
  private static final Series<Q> U = new AbstractInfiniteSeries<>() {
    private final Sequence mA = new A002895().skip();
    private Series<Q> mS = SQ.zero();
    private long mK = 1;
    @Override
    public Q coeff(final long n) {
      while (n >= mK) {
        mS = SQ.add(mS, SQ.multiply(SQ.pow(T, 2 * mK), new Q(mA.next(), 4 * mK)));
        ++mK;
      }
      return mS.coeff(n);
    }
  };

  /** Construct the sequence. */
  public A400069() {
    super(1, SQ.subtract(U, S));
  }

  @Override
  public Z next() {
    return super.next().multiply(mN);
  }
}
