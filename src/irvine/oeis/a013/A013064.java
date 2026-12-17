package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013064 arctanh(sinh(x)+arctan(x))=2*x+15/3!*x^3+713/5!*x^5+82481/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013064 extends EgfSequence {

  /** Construct the sequence. */
  public A013064() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sinh(x)+atan(x)))")));
  }
}
