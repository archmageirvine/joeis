package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012042 arctanh(sin(arcsinh(x)))=x+4/5!*x^5-80/7!*x^7+4240/9!*x^9-342400/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012042 extends EgfSequence {

  /** Construct the sequence. */
  public A012042() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(sin(asinh(x)))")));
  }
}
