package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013040 arctanh(sinh(x)+arcsin(x))=2*x+18/3!*x^3+938/5!*x^5+122066/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013040 extends EgfSequence {

  /** Construct the sequence. */
  public A013040() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sinh(x)+asin(x)))")));
  }
}
