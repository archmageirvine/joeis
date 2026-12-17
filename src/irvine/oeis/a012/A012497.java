package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012497 sin(cos(x)*arctan(x))=x-6/3!*x^3+100/5!*x^5-4256/7!*x^7+302352/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012497 extends EgfSequence {

  /** Construct the sequence. */
  public A012497() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((cos(x)*atan(x)))")));
  }
}
