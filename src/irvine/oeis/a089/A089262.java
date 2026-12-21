package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A089262 a(n) = 2^floor(log_2(n)) - 2^floor(log_2(n*2/3)).
 * @author Sean A. Irvine
 */
public class A089262 extends GfSequence {

  /** Construct the sequence. */
  public A089262() {
    super(0, SQ.divide(Series.createSum("2^k*(x^(2*2^k)-x^(3*2^k))", 0, k -> Functions.DIGIT_LENGTH.l(2, k)), SQ.oneMinusXToTheN(1)));
  }
}
