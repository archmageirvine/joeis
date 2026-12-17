package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013004 tanh(arctan(x)+tan(x))=2*x-16/3!*x^3+552/5!*x^5-41984/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013004 extends EgfSequence {

  /** Construct the sequence. */
  public A013004() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((atan(x)+tan(x)))")));
  }
}
