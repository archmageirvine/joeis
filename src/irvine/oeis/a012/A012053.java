package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012053 tan(sin(arctanh(x)))=x+3/3!*x^3+41/5!*x^5+1187/7!*x^7+54449/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012053 extends EgfSequence {

  /** Construct the sequence. */
  public A012053() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan(sin(atanh(x)))")));
  }
}
