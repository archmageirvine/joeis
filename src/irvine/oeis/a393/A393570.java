package irvine.oeis.a393;

import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A393570 Number of ordered set partitions of [n] with palindromic block sizes.
 * @author Sean A. Irvine
 */
public class A393570 extends EgfSequence {

  /** Construct the sequence. */
  public A393570() {
    super(0, SQ.divide(RationalSeriesEnum.EXP.s(), SQ.subtract(SQ.one(), Series.createSum("x^(2*k)/k!^2", 1))));
  }
}
