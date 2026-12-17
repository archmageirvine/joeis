package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009633 E.g.f. tan(cos(x)*x) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009633 extends EgfSequence {

  /** Construct the sequence. */
  public A009633() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((x*cos(x)))")));
  }
}
