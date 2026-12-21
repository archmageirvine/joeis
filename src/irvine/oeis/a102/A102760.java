package irvine.oeis.a102;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A102760 Number of partitions of n-set into "lists", in which every even list appears an even number of times, cf. A000262.
 * @author Sean A. Irvine
 */
public class A102760 extends EgfSequence {

  /** Construct the sequence. */
  public A102760() {
    super(0, SQ.multiply(SeriesParser.parse("exp(x/(1-x^2))"), Series.createProduct("cosh(x^(2*k))", 1)));
  }
}
