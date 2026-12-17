package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012848 tanh(sec(x)*arctanh(x))=x+3/3!*x^3-15/5!*x^5-1869/7!*x^7-88959/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012848 extends EgfSequence {

  /** Construct the sequence. */
  public A012848() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sec(x)*atanh(x)))")));
  }
}
