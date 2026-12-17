package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009510 Expansion of sin(tan(x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009510 extends EgfSequence {

  /** Construct the sequence. */
  public A009510() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(tan(x))/cosh(x)")));
  }
}
