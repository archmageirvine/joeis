package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013052 arctanh(sinh(x)+tan(x))=2*x+19/3!*x^3+1025/5!*x^5+138129/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013052 extends EgfSequence {

  /** Construct the sequence. */
  public A013052() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sinh(x)+tan(x)))")));
  }
}
