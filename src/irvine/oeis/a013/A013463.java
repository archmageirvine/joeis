package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013463 Expansion of e.g.f. sin(arctan(x) - arctanh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A013463 extends EgfSequence {

  /** Construct the sequence. */
  public A013463() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atan(x)-atanh(x)))")));
  }
}
