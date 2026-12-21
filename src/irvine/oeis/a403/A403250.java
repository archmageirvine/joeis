package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A403250 a(0) = 0, a(1) = 1; for n &gt;= 2, if n mod 4 = 0 then a(n) = a(n/4), and if n mod 4 != 0 then a(n) = a(floor(n/4)) + a(floor(n/4) + 1).
 * @author Sean A. Irvine
 */
public class A403250 extends GfSequence {

  /** Construct the sequence. */
  public A403250() {
    super(0, SQ.shift(Series.createProduct("1+x^(4^k)+x^(2*4^k)+x^(3*4^k)+x^(4*4^k)+x^(5*4^k)+x^(6*4^k)", 0, k -> Functions.DIGIT_LENGTH.l(4, k)), 1));
  }
}
