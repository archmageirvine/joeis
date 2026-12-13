package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333807 Sum of odd divisors of n that are &lt; sqrt(n).
 * @author Sean A. Irvine
 */
public class A333807 extends GfSequence {

  /** Construct the sequence. */
  public A333807() {
    super(1, Series.createSum("(2*k - 1) * x^(2*k*(2*k - 1)) / (1 - x^(2*k - 1))", 1));
  }
}
