package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013377 sin(sin(x)-arcsinh(x)) = -8/5!*x^5+224/7!*x^7-11024/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013377 extends EgfSequence {

  /** Construct the sequence. */
  public A013377() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sin(x)-asinh(x)))")));
  }
}
