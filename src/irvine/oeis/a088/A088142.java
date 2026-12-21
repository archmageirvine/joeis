package irvine.oeis.a088;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A088142 Number of partitions of n-set with 2 block sizes.
 * @author Sean A. Irvine
 */
public class A088142 extends EgfSequence {

  /** Construct the sequence. */
  public A088142() {
    super(3, SQ.divide(SQ.subtract(SQ.square(Series.createSum("exp(x^k/k!)-1", 1)), Series.createSum("(exp(x^k/k!)-1)^2", 1)), Q.TWO));
  }
}
