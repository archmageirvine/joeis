package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A343272 Partial sums of A170842.
 * @author Sean A. Irvine
 */
public class A343272 extends GfSequence {

  /** Construct the sequence. */
  public A343272() {
    super(0, SQ.divide(Series.createProduct("1 + 2*x^(2^k-1) + 3*x^(2^k)", 1, k -> Functions.DIGIT_LENGTH.l(2, k)), SQ.oneMinusXToTheN(1)));
  }
}
