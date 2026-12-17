package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012070 tanh(arcsin(arcsin(x)))=x+4/5!*x^5+136/7!*x^7+9424/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012070 extends EgfSequence {

  /** Construct the sequence. */
  public A012070() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh(asin(asin(x)))")));
  }
}
