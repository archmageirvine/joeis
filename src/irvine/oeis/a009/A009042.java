package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009042 Expansion of x*cos(sin(x)), odd terms only.
 * @author Sean A. Irvine
 */
public class A009042 extends EgfSequence {

  /** Construct the sequence. */
  public A009042() {
    super(0, 2, SQ.diff(SeriesParser.parse("x*cos(sin(x))")));
  }
}
