package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A403251 a(0) = 0, a(1) = 1; for n &gt;= 2, if n mod 5 = 0 then a(n) = a(n/5), and if n mod 5 != 0 then a(n) = a(floor(n/5)) + a(floor(n/5) + 1).
 * @author Sean A. Irvine
 */
public class A403251 extends GfSequence {

  /** Construct the sequence. */
  public A403251() {
    super(0, SQ.shift(Series.createProduct("1+x^(5^k)+x^(2*5^k)+x^(3*5^k)+x^(4*5^k)+x^(5*5^k)+x^(6*5^k)+x^(7*5^k)+x^(8*5^k)", 0, k -> Functions.DIGIT_LENGTH.l(5, k)), 1));
  }
}
