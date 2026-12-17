package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013132 sin(tanh(x)+arcsin(x))=2*x-9/3!*x^3+97/5!*x^5-2975/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013132 extends EgfSequence {

  /** Construct the sequence. */
  public A013132() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tanh(x)+asin(x)))")));
  }
}
