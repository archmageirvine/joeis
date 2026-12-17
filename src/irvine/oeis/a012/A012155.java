package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012155 E.g.f.: arcsin(tan(sinh(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A012155 extends EgfSequence {

  /** Construct the sequence. */
  public A012155() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(tan(sinh(x)))")));
  }
}
