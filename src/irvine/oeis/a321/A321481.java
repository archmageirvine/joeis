package irvine.oeis.a321;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A321481 Expansion of Sum_{n&gt;=1} q^(n*(n-1)) / (1-q)^n.
 * @author Sean A. Irvine
 */
public class A321481 extends GfSequence {

  /** Construct the sequence. */
  public A321481() {
    super(0, Series.createSum("x^(k*(k-1)) / (1-x)^k", 0));
  }
}
