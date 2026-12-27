package irvine.oeis.a373;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A373744 Triangle read by rows: the almost-Riordan array ( 1/(1-x) | 2/((1-x)*(1+sqrt(1-4*x))), (1-2*x-sqrt(1-4*x))/(2*x) ).
 * @author Gregory Morse
 */
public class A373744 extends Triangle {

  private final List<Series<Q>> mColumns = new ArrayList<>();
  private final Series<Q> mFactor;
  private final Function<Q, Z> mExtract;

  protected A373744(final String first, final String g, final String f, final Function<Q, Z> extract) {
    mColumns.add(SeriesParser.parse(first));
    mColumns.add(SeriesParser.parse(g));
    mFactor = SeriesParser.parse(f);
    mExtract = extract;
  }

  @Override
  protected Z compute(final int n, final int k) {
    while (mColumns.size() <= k) {
      mColumns.add(SeriesRing.SQ.multiply(mColumns.get(mColumns.size() - 1), mFactor));
    }
    return mExtract.apply(mColumns.get(k).coeff(k == 0 ? n : n - 1));
  }

  /** Construct the sequence. */
  public A373744() {
    this("1/(1-x)", "2/((1-x)*(1+sqrt(1-4*x)))", "2*x/(1-2*x+sqrt(1-4*x))", Q::toZ);
  }
}
