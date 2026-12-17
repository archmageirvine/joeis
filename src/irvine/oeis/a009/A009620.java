package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009620 Expansion of sinh(x)*cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009620 extends EgfSequence {

  /** Construct the sequence. */
  public A009620() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(tan(x))*sinh(x))")));
  }
}
