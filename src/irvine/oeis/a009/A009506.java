package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009506 Expansion of sin(tan(x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009506 extends EgfSequence {

  /** Construct the sequence. */
  public A009506() {
    super(0, 2, SQ.diff(SeriesParser.parse("(sin(tan(x))*cosh(x))")));
  }
}
