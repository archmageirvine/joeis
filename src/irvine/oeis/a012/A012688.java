package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012688 arcsin(tanh(x)*cos(x))=x-4/3!*x^3+576/7!*x^7+8960/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012688 extends EgfSequence {

  /** Construct the sequence. */
  public A012688() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((tanh(x)*cos(x)))")));
  }
}
