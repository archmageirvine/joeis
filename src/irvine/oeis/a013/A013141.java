package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013141 sin(tanh(x)+arctan(x))=2*x-12/3!*x^3+232/5!*x^5-8960/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013141 extends EgfSequence {

  /** Construct the sequence. */
  public A013141() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tanh(x)+atan(x)))")));
  }
}
