package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009690 Expansion of tan(tan(sin(x))).
 * @author Sean A. Irvine
 */
public class A009690 extends EgfSequence {

  /** Construct the sequence. */
  public A009690() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(tan(sin(x)))")));
  }
}
