package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009539 Expansion of sin(x)*cosh(tan(x)).
 * @author Sean A. Irvine
 */
public class A009539 extends EgfSequence {

  /** Construct the sequence. */
  public A009539() {
    super(0, 2, SQ.diff(SeriesParser.parse("(cosh(tan(x))*sin(x))")));
  }
}
