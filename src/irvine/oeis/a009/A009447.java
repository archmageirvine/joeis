package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009447 Expansion of sin(cosh(x)*x).
 * @author Sean A. Irvine
 */
public class A009447 extends EgfSequence {

  /** Construct the sequence. */
  public A009447() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((x*cosh(x)))")));
  }
}
