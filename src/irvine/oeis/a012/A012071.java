package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012071 arctanh(arcsin(arcsin(x)))=x+4/3!*x^3+92/5!*x^5+5160/7!*x^7+532880/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012071 extends EgfSequence {

  /** Construct the sequence. */
  public A012071() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(asin(asin(x)))")));
  }
}
