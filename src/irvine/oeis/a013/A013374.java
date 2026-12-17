package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013374 arcsinh(sin(x)-sinh(x))=-2/3!*x^3-2/7!*x^7+2240/9!*x^9-2/11!*x^11...
 * @author Sean A. Irvine
 */
public class A013374 extends EgfSequence {

  /** Construct the sequence. */
  public A013374() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sin(x)-sinh(x)))")));
  }
}
