package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012841 sin(sec(x)*arctanh(x))=x+4/3!*x^3+20/5!*x^5-1024/7!*x^7-147568/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012841 extends EgfSequence {

  /** Construct the sequence. */
  public A012841() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sec(x)*atanh(x)))")));
  }
}
