package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009729 Expansion of tan(x)*cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009729 extends EgfSequence {

  /** Construct the sequence. */
  public A009729() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(tan(x))*tan(x))")));
  }
}
