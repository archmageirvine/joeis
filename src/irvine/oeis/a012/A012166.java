package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012166 arctanh(tan(arcsinh(x))) = x+3/3!*x^3+49/5!*x^5+1915/7!*x^7+143905/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012166 extends EgfSequence {

  /** Construct the sequence. */
  public A012166() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(tan(asinh(x)))")));
  }
}
