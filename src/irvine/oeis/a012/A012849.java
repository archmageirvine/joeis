package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012849 arctanh(sec(x)*arctanh(x))=x+7/3!*x^3+193/5!*x^5+13319/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012849 extends EgfSequence {

  /** Construct the sequence. */
  public A012849() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*atanh(x)))")));
  }
}
