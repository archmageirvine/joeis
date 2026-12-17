package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012744 sinh(arctanh(x)*cos(x))=x+504/7!*x^7+24384/9!*x^9+2375296/11!*x^11...
 * @author Sean A. Irvine
 */
public class A012744 extends EgfSequence {

  /** Construct the sequence. */
  public A012744() {
    super(0, 2, SQ.diff(SeriesParser.parse("sinh((atanh(x)*cos(x)))")));
  }
}
