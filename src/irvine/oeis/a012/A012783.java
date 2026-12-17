package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012783 sin(sec(x)*arcsin(x))=x+3/3!*x^3+5/5!*x^5-889/7!*x^7-82167/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012783 extends EgfSequence {

  /** Construct the sequence. */
  public A012783() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sec(x)*asin(x)))")));
  }
}
