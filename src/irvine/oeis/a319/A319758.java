package irvine.oeis.a319;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A319758 Expansion of Product_{k&gt;=1} 1/(1 - Sum_{j=1..k} x^(j*k)).
 * @author Sean A. Irvine
 */
public class A319758 extends GfSequence {

  /** Construct the sequence. */
  public A319758() {
    super(0, Series.createProduct("(1 - x^k)/(1 - 2*x^k + x^(k*(k+1)))", 1));
  }
}
