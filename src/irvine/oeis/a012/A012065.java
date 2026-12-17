package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012065 Expansion of e.g.f. tan(arcsin(arcsin(x))).
 * @author Sean A. Irvine
 */
public class A012065 extends EgfSequence {

  /** Construct the sequence. */
  public A012065() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(asin(asin(x)))")));
  }
}
