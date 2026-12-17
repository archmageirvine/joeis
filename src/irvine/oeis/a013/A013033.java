package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013033 sin(sinh(x)+arcsin(x))=2*x-6/3!*x^3-38/5!*x^5-182/7!*x^7-7118/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013033 extends EgfSequence {

  /** Construct the sequence. */
  public A013033() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sinh(x)+asin(x)))")));
  }
}
