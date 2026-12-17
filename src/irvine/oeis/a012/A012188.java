package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012188 E.g.f. sinh(arctan(sin(x))) odd powers only.
 * @author Sean A. Irvine
 */
public class A012188 extends EgfSequence {

  /** Construct the sequence. */
  public A012188() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh(atan(sin(x)))")));
  }
}
