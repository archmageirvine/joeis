package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009730 Expansion of tan(x)*cos(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009730 extends EgfSequence {

  /** Construct the sequence. */
  public A009730() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(tanh(x))*tan(x))")));
  }
}
