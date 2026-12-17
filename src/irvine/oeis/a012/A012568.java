package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012568 arctanh(sinh(x)*cos(x))=x-20/5!*x^5-560/7!*x^7-7920/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012568 extends EgfSequence {

  /** Construct the sequence. */
  public A012568() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sinh(x)*cos(x)))")));
  }
}
