package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012135 arcsin(arcsin(arctanh(x)))=x+4/3!*x^3+92/5!*x^5+5272/7!*x^7+567440/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012135 extends EgfSequence {

  /** Construct the sequence. */
  public A012135() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin(asin(atanh(x)))")));
  }
}
