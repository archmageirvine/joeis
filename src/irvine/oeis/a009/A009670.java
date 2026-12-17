package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009670 E.g.f. tan(sin(x)*cos(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009670 extends EgfSequence {

  /** Construct the sequence. */
  public A009670() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sin(x)*cos(x)))")));
  }
}
