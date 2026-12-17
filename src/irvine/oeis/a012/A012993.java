package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012993 arctanh(arctan(x)+arcsin(x))=2*x+15/3!*x^3+721/5!*x^5+84049/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012993 extends EgfSequence {

  /** Construct the sequence. */
  public A012993() {
    super(0, 2, SQ.diff(SeriesParser.parse("atanh((atan(x)+asin(x)))")));
  }
}
