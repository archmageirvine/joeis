package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333805 Number of odd divisors of n that are &lt; sqrt(n).
 * @author Sean A. Irvine
 */
public class A333805 extends GfSequence {

  /** Construct the sequence. */
  public A333805() {
    super(1, Series.createSum("x^(2*k*(2*k - 1)) / (1 - x^(2*k - 1))", 1, k -> Functions.SQRT.l(k / 2)));
  }
}
