package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333816 Number of ways to write n as the difference of two hexagonal numbers.
 * @author Sean A. Irvine
 */
public class A333816 extends GfSequence {

  /** Construct the sequence. */
  public A333816() {
    super(1, Series.createSum("x^(k*(2*k - 1)) / (1 - x^(4*k))", 1));
  }
}
