package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012830 arctanh(sec(x)*arcsinh(x))=x+4/3!*x^3+88/5!*x^5+4184/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012830 extends EgfSequence {

  /** Construct the sequence. */
  public A012830() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*asinh(x)))")));
  }
}
