package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012010 arctan(sin(sin(x))) = x - 4/3!*x^3 + 76/5!*x^5 - 3592/7!*x^7 + 317968/9!*x^9 - ....
 * @author Sean A. Irvine
 */
public class A012010 extends EgfSequence {

  /** Construct the sequence. */
  public A012010() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan(sin(sin(x)))")));
  }
}
