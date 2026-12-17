package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009713 Expansion of tan(tanh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009713 extends EgfSequence {

  /** Construct the sequence. */
  public A009713() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tanh(tan(x)))")));
  }
}
