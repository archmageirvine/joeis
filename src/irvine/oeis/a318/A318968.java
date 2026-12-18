package irvine.oeis.a318;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A318968 Expansion of exp(Sum_{k&gt;=1} ( Sum_{d|k, d odd} d^k ) * x^k/k).
 * @author Sean A. Irvine
 */
public class A318968 extends GfSequence {

  /** Construct the sequence. */
  public A318968() {
    super(0, Series.createProduct("1/(1 - (2*k - 1)^(2*k-1)*x^(2*k-1))^(1/(2*k-1))", 1));
  }
}
