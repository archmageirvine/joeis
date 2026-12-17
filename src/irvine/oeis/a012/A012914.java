package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012914 tan(arcsin(x)+sin(x))=2*x+16/3!*x^3+522/5!*x^5+36720/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012914 extends EgfSequence {

  /** Construct the sequence. */
  public A012914() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((asin(x)+sin(x)))")));
  }
}
