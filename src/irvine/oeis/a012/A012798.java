package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012798 arctanh(sec(x)*tan(x))=x+7/3!*x^3+185/5!*x^5+12367/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012798 extends EgfSequence {

  /** Construct the sequence. */
  public A012798() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*tan(x)))")));
  }
}
