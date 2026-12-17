package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012981 arctanh(arctan(x)+sin(x))=2*x+13/3!*x^3+553/5!*x^5+57839/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012981 extends EgfSequence {

  /** Construct the sequence. */
  public A012981() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((atan(x)+sin(x)))")));
  }
}
