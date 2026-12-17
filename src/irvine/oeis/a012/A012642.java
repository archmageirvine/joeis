package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012642 arctanh(arcsinh(x)*cos(x))=x-2/3!*x^3-32/5!*x^5+152/7!*x^7+48448/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012642 extends EgfSequence {

  /** Construct the sequence. */
  public A012642() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((asinh(x)*cos(x)))")));
  }
}
