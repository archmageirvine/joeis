package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009663 Expansion of tan(sin(x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009663 extends EgfSequence {

  /** Construct the sequence. */
  public A009663() {
    super(0, 2, SQ.diff(SeriesParser.parse("(tan(sin(x))*cosh(x))")));
  }
}
