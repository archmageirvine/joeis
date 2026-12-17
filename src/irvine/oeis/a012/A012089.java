package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012089 Expansion of e.g.f. tan(arcsin(arctan(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012089 extends EgfSequence {

  /** Construct the sequence. */
  public A012089() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(asin(atan(x)))")));
  }
}
