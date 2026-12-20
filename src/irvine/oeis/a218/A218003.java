package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A218003 Number of degree-n permutations of order a power of 3.
 * @author Sean A. Irvine
 */
public class A218003 extends EgfSequence {

  /** Construct the sequence. */
  public A218003() {
    super(0, RationalSeriesEnum.EXP.s(Series.createSum("x^(3^k)/3^k", 0, k -> Functions.DIGIT_LENGTH.l(3, k))));
  }
}
