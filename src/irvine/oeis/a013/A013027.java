package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013027 arcsin(sinh(x)+sin(x))=2*x+8/3!*x^3+290/5!*x^5+28968/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013027 extends EgfSequence {

  /** Construct the sequence. */
  public A013027() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sinh(x)+sin(x)))")));
  }
}
