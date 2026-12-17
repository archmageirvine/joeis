package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012101 Expansion of tan(arcsin(sinh(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012101 extends EgfSequence {

  /** Construct the sequence. */
  public A012101() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(asin(sinh(x)))")));
  }
}
