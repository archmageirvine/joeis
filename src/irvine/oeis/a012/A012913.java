package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012913 Expansion of e.g.f. arcsin(arcsin(x)+sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012913 extends EgfSequence {

  /** Construct the sequence. */
  public A012913() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((asin(x)+sin(x)))")));
  }
}
