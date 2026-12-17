package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012834 arcsin(sec(x)*tanh(x))=x+2/3!*x^3+40/5!*x^5+1192/7!*x^7+87680/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012834 extends EgfSequence {

  /** Construct the sequence. */
  public A012834() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*tanh(x)))")));
  }
}
