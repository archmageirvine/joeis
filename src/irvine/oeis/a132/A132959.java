package irvine.oeis.a132;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A132959 Total number of all distinct list sizes in all partitions of [n] into lists, cf. A000262.
 * @author Sean A. Irvine
 */
public class A132959 extends EgfSequence {

  /** Construct the sequence. */
  public A132959() {
    super(1, SQ.multiply(SeriesParser.parse("exp(x/(1-x))"), Series.createSum("1-exp(-x^k)", 1)));
  }
}
