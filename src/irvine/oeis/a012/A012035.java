package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012035 sin(sin(arcsinh(x))) = x-3/3!*x^3+41/5!*x^5-1291/7!*x^7+73169/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012035 extends EgfSequence {

  /** Construct the sequence. */
  public A012035() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin(sin(asinh(x)))")));
  }
}
