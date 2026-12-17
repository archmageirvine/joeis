package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012484 arctan(cos(x)*arcsin(x))=x-4/3!*x^3+68/5!*x^5-3064/7!*x^7+265936/9!*x^9...
 * @author Sean A. Irvine
 */
public class A012484 extends EgfSequence {

  /** Construct the sequence. */
  public A012484() {
    super(0, 2, SQ.diff(SeriesParser.parse("atan((cos(x)*asin(x)))")));
  }
}
