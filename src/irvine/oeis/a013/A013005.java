package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013005 arctanh(arctan(x)+tan(x))=2*x+16/3!*x^3+808/5!*x^5+98432/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013005 extends EgfSequence {

  /** Construct the sequence. */
  public A013005() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((atan(x)+tan(x)))")));
  }
}
