package irvine.oeis.a402;

import irvine.math.series.Series;
import irvine.oeis.a028.A028930;
import irvine.oeis.a028.A028959;
import irvine.oeis.gf.GfSequence;

/**
 * A402753 Expansion of g.f. Phi^3*F^5, where Phi = g.f. for A028930 and F = g.f. for A028959.
 * @author Sean A. Irvine
 */
public class A402753 extends GfSequence {

  /** Construct the sequence. */
  public A402753() {
    super(0, SQ.multiply(SQ.pow(Series.create(new A028930()), 3), SQ.pow(Series.create(new A028959()), 5)));
  }
}
