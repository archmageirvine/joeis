package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012502 sinh(cos(x)*arctan(x))=x-4/3!*x^3+1304/7!*x^7-109120/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012502 extends EgfSequence {

  /** Construct the sequence. */
  public A012502() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((cos(x)*atan(x)))")));
  }
}
