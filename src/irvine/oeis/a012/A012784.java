package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012784 arcsin(sec(x)*arcsin(x))=x+5/3!*x^3+93/5!*x^5+4545/7!*x^7+443065/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012784 extends EgfSequence {

  /** Construct the sequence. */
  public A012784() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((sec(x)*asin(x)))")));
  }
}
