package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009530 Expansion of e.g.f. sin(tanh(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009530 extends EgfSequence {

  /** Construct the sequence. */
  public A009530() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tanh(x)/cos(x)))")));
  }
}
