package irvine.oeis.a188;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A188172 Number of divisors d of n of the form d == 7 (mod 8).
 * @author Sean A. Irvine
 */
public class A188172 extends GfSequence {

  /** Construct the sequence. */
  public A188172() {
    super(1, Series.createSum("x^(7*k)/(1 - x^(8*k))", 1));
  }
}

