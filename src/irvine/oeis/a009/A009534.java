package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009534 Expansion of sin(x)*cos(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009534 extends EgfSequence {

  /** Construct the sequence. */
  public A009534() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cos(sinh(x))*sin(x))")));
  }
}
