package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012919 tanh(arcsin(x)+sin(x))=2*x-16/3!*x^3+522/5!*x^5-36272/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012919 extends EgfSequence {

  /** Construct the sequence. */
  public A012919() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((asin(x)+sin(x)))")));
  }
}
