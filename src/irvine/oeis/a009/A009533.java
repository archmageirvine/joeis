package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009533 Expansion of sin(x)*cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009533 extends EgfSequence {

  /** Construct the sequence. */
  public A009533() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(sin(x))*sin(x))")));
  }
}
