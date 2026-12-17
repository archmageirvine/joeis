package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009723 Expansion of tan(tanh(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009723 extends EgfSequence {

  /** Construct the sequence. */
  public A009723() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tanh(x)/cos(x)))")));
  }
}
