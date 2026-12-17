package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013464 arctan(arctan(x)-arctanh(x))=-4/3!*x^3-1440/7!*x^7+35840/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013464 extends EgfSequence {

  /** Construct the sequence. */
  public A013464() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((atan(x)-atanh(x)))")));
  }
}
