package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012146 Expansion of e.g.f. arcsin(tan(sin(x))) (only odd powers).
 * @author Sean A. Irvine
 */
public class A012146 extends EgfSequence {

  /** Construct the sequence. */
  public A012146() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(sin(x)))")));
  }
}
