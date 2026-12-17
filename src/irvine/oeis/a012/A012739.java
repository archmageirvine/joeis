package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012739 sin(arctanh(x)*cos(x))=x-2/3!*x^3+20/5!*x^5-16/7!*x^7+14096/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012739 extends EgfSequence {

  /** Construct the sequence. */
  public A012739() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((atanh(x)*cos(x)))")));
  }
}
