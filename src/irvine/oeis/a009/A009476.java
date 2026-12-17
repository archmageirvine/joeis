package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009476 Expansion of sin(sin(x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009476 extends EgfSequence {

  /** Construct the sequence. */
  public A009476() {
    super(0, 2, SQ.diff(SeriesParser.parse("(sin(sin(x))*cosh(x))")));
  }
}
