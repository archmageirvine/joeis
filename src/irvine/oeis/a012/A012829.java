package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012829 tanh(sec(x)*arcsinh(x))=x-504/7!*x^7+11904/9!*x^9-1023616/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012829 extends EgfSequence {

  /** Construct the sequence. */
  public A012829() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((sec(x)*asinh(x)))")));
  }
}
