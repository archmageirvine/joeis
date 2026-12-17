package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009677 Expansion of e.g.f. tan(sinh(sin(x))), odd powers only.
 * @author Sean A. Irvine
 */
public class A009677 extends EgfSequence {

  /** Construct the sequence. */
  public A009677() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sinh(sin(x)))")));
  }
}
