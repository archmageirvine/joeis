package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A403419 Expansion of 64/(614125*E_6(q)^2 - 614061*E_4(q)^3).
 * @author Sean A. Irvine
 */
public class A403419 extends GfSequence {

  /** Construct the sequence. */
  public A403419() {
    super(0, SQ.inverse(SQ.subtract(SeriesParser.parse("A004009(x)^3"), SQ.shift(SQ.multiply(SQ.pow(Series.createProduct("1 - x^k", 1), 24), Q.valueOf(16581375)), 1))));
  }
}
