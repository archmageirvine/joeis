package irvine.oeis.a097;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A097146 Total sum of maximum list sizes in all sets of lists of n-set, cf. A000262.
 * @author Sean A. Irvine
 */
public class A097146 extends EgfSequence {

  /** Construct the sequence. */
  public A097146() {
    super(0, SQ.multiply(SeriesParser.parse("exp(x/(1-x))"), Series.createSum("1-exp(x^k/(x-1))", 1)));
  }
}
