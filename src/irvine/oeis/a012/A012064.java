package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012064 arcsin(arcsin(arcsin(x)))=x+3/3!*x^3+57/5!*x^5+2747/7!*x^7+249777/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012064 extends EgfSequence {

  /** Construct the sequence. */
  public A012064() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(asin(x)))")));
  }
}
