package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009840 Expansion of tanh(x)/cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009840 extends EgfSequence {

  /** Construct the sequence. */
  public A009840() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(x)/cos(sin(x))")));
  }
}
