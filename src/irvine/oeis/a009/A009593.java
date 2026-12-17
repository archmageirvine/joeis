package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009593 Expansion of e.g.f. sinh(sin(x)*cos(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009593 extends EgfSequence {

  /** Construct the sequence. */
  public A009593() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((sin(x)*cos(x)))")));
  }
}
