package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012487 arcsinh(cos(x)*arcsin(x))=x-3/3!*x^3+33/5!*x^5-1155/7!*x^7+91553/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012487 extends EgfSequence {

  /** Construct the sequence. */
  public A012487() {
    super(0, 2, SQ.diff(SeriesParser.parse("asinh((cos(x)*asin(x)))")));
  }
}
