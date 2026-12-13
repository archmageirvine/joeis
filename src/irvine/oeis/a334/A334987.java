package irvine.oeis.a334;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A334987 Sum of centered triangular numbers dividing n.
 * @author Sean A. Irvine
 */
public class A334987 extends GfSequence {

  /** Construct the sequence. */
  public A334987() {
    super(1, Series.createSum("(3*k*(k - 1)/2 + 1) * x^(3*k*(k - 1)/2 + 1) / (1 - x^(3*k*(k - 1)/2 + 1))", 1));
  }
}
