package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012195 arcsin(arctan(arcsin(x)))=x+12/5!*x^5+80/7!*x^7+13776/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012195 extends EgfSequence {

  /** Construct the sequence. */
  public A012195() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(atan(asin(x)))")));
  }
}
