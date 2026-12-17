package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012917 sinh(arcsin(x) + sin(x)) = 2*x+8/3!*x^3+42/5!*x^5+1192/7!*x^7 ... .
 * @author Sean A. Irvine
 */
public class A012917 extends EgfSequence {

  /** Construct the sequence. */
  public A012917() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((asin(x)+sin(x)))")));
  }
}
