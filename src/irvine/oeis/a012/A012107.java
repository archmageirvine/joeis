package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012107 arctanh(arcsin(sinh(x)))=x+4/3!*x^3+84/5!*x^5+4432/7!*x^7+432144/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012107 extends EgfSequence {

  /** Construct the sequence. */
  public A012107() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(sinh(x)))")));
  }
}
