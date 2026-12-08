package irvine.oeis.a260;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A2446181 + Sum_{n>=1} x^n*(1 + x^(n-1))^n + x^(n^2)/(1 + x^(n+1))^n.
 * @author Sean A. Irvine
 */
public class A260116 extends GfSequence {

  /** Construct the sequence. */
  public A260116() {
    super(0, SQ.add(SQ.one(), Series.createSum("x^k*(1 + x^(k-1))^k + x^(k^2)/(1 + x^(k+1))^k", 1)));
  }
}

