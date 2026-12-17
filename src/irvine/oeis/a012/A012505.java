package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012505 arctanh(cos(x)*arctan(x))=x-3/3!*x^3-27/5!*x^5+777/7!*x^7+48905/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012505 extends EgfSequence {

  /** Construct the sequence. */
  public A012505() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((cos(x)*atan(x)))")));
  }
}
