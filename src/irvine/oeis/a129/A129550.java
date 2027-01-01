package irvine.oeis.a129;

import java.util.ArrayList;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A129550 Number of real polynomial invariants for the action of 4 copies of U(2) on the fourth tensor power of C^2.
 * @author Sean A. Irvine
 */
public class A129550 extends GfSequence {

  private static Series<Q> build() {
    final Series<Q> r = SeriesParser.parse("1 + 6*x^6 + 46*x^8 + 110*x^10 + 344*x^12 + 844*x^14 + 2154*x^16 + 4606*x^18 + 9397*x^20 + 16848*x^22 + 28747*x^24 + 44580*x^26 + 65366*x^28 + 88036*x^30 + 111909*x^32 + 131368*x^34 + 145676*x^36 + 149860/2*x^38");
    final ArrayList<Q> t = new ArrayList<>();
    for (int k = 0; k < 77; ++k) {
      t.add(r.coeff(76 - k));
    }
    final Series<Q> rp = SQ.add(r, Series.create(t));
    return SQ.divide(rp, SeriesParser.parse("(1 - x^2)*(1 - x^4)^7*(1 - x^6)^6*(1 - x^8)^4*(1 - x^10)"));
  }

  /** Construct the sequence. */
  public A129550() {
    super(0, 2, build());
  }
}
