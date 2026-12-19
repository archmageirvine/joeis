package irvine.oeis.a132;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A132963 Total number of distinct block sizes in all partitions of [n].
 * @author Sean A. Irvine
 */
public class A132963 extends EgfSequence {

  /** Construct the sequence. */
  public A132963() {
    super(1, SQ.multiply(SeriesParser.parse("exp(exp(x)-1)"), Series.createSum("1-exp(-x^k/k!)", 1)));
  }
}
