package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012047 arcsinh(sin(tanh(x)))=x-4/3!*x^3+76/5!*x^5-3536/7!*x^7+317392/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012047 extends EgfSequence {

  /** Construct the sequence. */
  public A012047() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh(sin(tanh(x)))")));
  }
}
