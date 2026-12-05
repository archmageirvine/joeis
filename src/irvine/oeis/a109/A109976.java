package irvine.oeis.a109;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A109976 Diagonal sums of number triangle A109974.
 * @author Sean A. Irvine
 */
public class A109976 extends GfSequence {

  /** Construct the sequence. */
  public A109976() {
    super(0, Series.createSum("x^(k-1)/((1-x^k)*(1-k*x^2))", 1, k -> k + 1));
  }
}

