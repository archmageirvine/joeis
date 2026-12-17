package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009678 Expansion of tan(sinh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009678 extends EgfSequence {

  /** Construct the sequence. */
  public A009678() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sinh(tan(x)))")));
  }
}
