package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012689 arctan(tanh(x)*cos(x))=x-7/3!*x^3+165/5!*x^5-10827/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012689 extends EgfSequence {

  /** Construct the sequence. */
  public A012689() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((tanh(x)*cos(x)))")));
  }
}
