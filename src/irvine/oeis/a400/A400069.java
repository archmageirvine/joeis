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
 * A400069 Number of closed non-backtracking walks of length n (cyclically non-backtracking, i.e., tailless) starting and ending at a fixed site of the pyrochlore network.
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
      while (2 * n >= mK) {
        final Z t = mA.next();
        mS = SQ.add(mS, SQ.multiply(SQ.pow(T, 2 * mK), new Q(t, 4 * mK)));
        ++mK;
      }
      return mS.coeff(n);
    }
  };
  private static final Series<Q> V = new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return SQ.subtract(U, S).coeff(n).multiply(n);
    }
  };

  /** Construct the sequence. */
  public A400069() {
    super(1, V);
  }
}
