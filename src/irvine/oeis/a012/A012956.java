package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012956 arctanh(tan(x)+arcsin(x))=2*x+19/3!*x^3+1033/5!*x^5+139697/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012956 extends EgfSequence {

  /** Construct the sequence. */
  public A012956() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((tan(x)+asin(x)))")));
  }
}
