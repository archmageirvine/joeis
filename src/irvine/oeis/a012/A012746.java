package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012746 arctanh(arctanh(x)*cos(x)) = x+1/3!*x^3+13/5!*x^5+677/7!*x^7+54937/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012746 extends EgfSequence {

  /** Construct the sequence. */
  public A012746() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((atanh(x)*cos(x)))")));
  }
}
