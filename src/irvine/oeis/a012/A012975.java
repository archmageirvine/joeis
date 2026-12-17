package irvine.oeis.a012;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A012975 arcsin(arctan(x)+sin(x))=2*x+5/3!*x^3+193/5!*x^5+16319/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012975 extends EgfSequence {

  /** Construct the sequence. */
  public A012975() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((atan(x)+sin(x)))")));
  }
}
