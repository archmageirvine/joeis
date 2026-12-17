package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012016 arctanh(sin(tan(x)))=x+3/3!*x^3+41/5!*x^5+1299/7!*x^7+74609/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012016 extends EgfSequence {

  /** Construct the sequence. */
  public A012016() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(sin(tan(x)))")));
  }
}
