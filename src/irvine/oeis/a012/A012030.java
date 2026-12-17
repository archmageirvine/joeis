package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012030 arctan(sin(sinh(x))) = x - 2/3!*x^3 +16/5!*x^5 - 440/7!*x^7 + 20224/9!*x^9 - ....
 * @author Sean A. Irvine
 */
public class A012030 extends EgfSequence {

  /** Construct the sequence. */
  public A012030() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(sinh(x)))")));
  }
}
