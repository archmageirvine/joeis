package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009671 Expansion of e.g.f. tan(sin(x)*cosh(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A009671 extends EgfSequence {

  /** Construct the sequence. */
  public A009671() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sin(x)*cosh(x)))")));
  }
}
