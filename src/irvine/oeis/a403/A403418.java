package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A403418 Expansion of 4/(125*E_6(q)^2 - 121*E_4(q)^3).
 * @author Sean A. Irvine
 */
public class A403418 extends GfSequence {

  /** Construct the sequence. */
  public A403418() {
    super(0, SQ.inverse(SQ.subtract(SeriesParser.parse("A004009(x)^3"), SQ.shift(SQ.multiply(SQ.pow(Series.createProduct("1 - x^k", 1), 24), Q.valueOf(54000)), 1))));
  }
}
