package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012785 tan(sec(x)*arcsin(x))=x+6/3!*x^3+140/5!*x^5+7616/7!*x^7+731856/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012785 extends EgfSequence {

  /** Construct the sequence. */
  public A012785() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((sec(x)*asin(x)))")));
  }
}
