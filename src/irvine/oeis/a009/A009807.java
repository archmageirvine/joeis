package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009807 Expansion of tanh(tan(sin(x))).
 * @author Sean A. Irvine
 */
public class A009807 extends EgfSequence {

  /** Construct the sequence. */
  public A009807() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(tan(sin(x)))")));
  }
}
