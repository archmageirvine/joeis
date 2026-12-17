package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012191 arctanh(arctan(sin(x))) = x - 1/3!*x^3 + 9/5!*x^5 - 393/7!*x^7 + 25329/9!*x^9 - ...
 * @author Sean A. Irvine
 */
public class A012191 extends EgfSequence {

  /** Construct the sequence. */
  public A012191() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh(atan(sin(x)))")));
  }
}
