package irvine.oeis.a095;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A095118 a(n) is the sum of the squares of the divisors of n which are &lt;= sqrt(n).
 * @author Sean A. Irvine
 */
public class A095118 extends GfSequence {

  /** Construct the sequence. */
  public A095118() {
    super(1, Series.createSum("(k^2)*x^(k^2)/(1-x^k)", 0));
  }
}
