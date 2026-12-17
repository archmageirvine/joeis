package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012817 arcsinh(sec(x)*sinh(x))=x+3/3!*x^3+5/5!*x^5-217/7!*x^7+2505/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012817 extends EgfSequence {

  /** Construct the sequence. */
  public A012817() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((sec(x)*sinh(x)))")));
  }
}
