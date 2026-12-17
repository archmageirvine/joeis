package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013099 arctanh(arcsinh(x)+tan(x)) = 2*x+17/3!*x^3+873/5!*x^5+110127/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013099 extends EgfSequence {

  /** Construct the sequence. */
  public A013099() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((asinh(x)+tan(x)))")));
  }
}
