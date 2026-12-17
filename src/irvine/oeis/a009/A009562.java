package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009562 Expansion of e.g.f. sin(x/cos(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009562 extends EgfSequence {

  /** Construct the sequence. */
  public A009562() {
    super(1, 2, SQ.integrate(SeriesParser.parse("sin((x/cos(x)))")));
  }
}
