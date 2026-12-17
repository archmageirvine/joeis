package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012119 arctanh(arcsin(arcsinh(x)))=x+2/3!*x^3+32/5!*x^5+1000/7!*x^7+68480/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012119 extends EgfSequence {

  /** Construct the sequence. */
  public A012119() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(asinh(x)))")));
  }
}
