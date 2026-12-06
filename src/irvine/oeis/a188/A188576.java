package irvine.oeis.a188;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A188576 Number of compositions of n with the LMV property.
 * @author Sean A. Irvine
 */
public class A188576 extends GfSequence {

  /** Construct the sequence. */
  public A188576() {
    super(1, Series.createSum("1/(1 - x*(1-x^(k-2))/(1-x) - x^k) - 1/(1 - x*(1-x^(k-2))/(1-x))", 2));
  }
}

