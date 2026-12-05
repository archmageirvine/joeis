package irvine.oeis.a171;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A171844 Row sums of triangle A171843.
 * @author Sean A. Irvine
 */
public class A171844 extends GfSequence {

  /** Construct the sequence. */
  public A171844() {
    super(1, Series.createSum("x^k*(1 - x^k)/((1 - x)*(1 - 2*x + x^2 - x^k))", 1));
  }
}

