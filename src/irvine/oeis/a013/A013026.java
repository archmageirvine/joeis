package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013026 sin(sinh(x)+sin(x))=2*x-8/3!*x^3+34/5!*x^5-296/7!*x^7+4546/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013026 extends EgfSequence {

  /** Construct the sequence. */
  public A013026() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sinh(x)+sin(x)))")));
  }
}
