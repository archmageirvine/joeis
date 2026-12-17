package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012489 arctanh(cos(x)*arcsin(x))=x-12/5!*x^5-168/7!*x^7+8144/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012489 extends EgfSequence {

  /** Construct the sequence. */
  public A012489() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((cos(x)*asin(x)))")));
  }
}
