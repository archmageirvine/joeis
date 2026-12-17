package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012837 arctanh(sec(x)*tanh(x))=x+3/3!*x^3+65/5!*x^5+2723/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012837 extends EgfSequence {

  /** Construct the sequence. */
  public A012837() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((sec(x)*tanh(x)))")));
  }
}
