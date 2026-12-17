package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012094 E.g.f.: tanh(arcsin(arctan(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A012094 extends EgfSequence {

  /** Construct the sequence. */
  public A012094() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(asin(atan(x)))")));
  }
}
