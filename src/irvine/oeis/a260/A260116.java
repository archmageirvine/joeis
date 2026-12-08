package irvine.oeis.a260;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A260116 G.f.: Sum_{n=-oo..+oo} (x + x^n)^n.
 * @author Sean A. Irvine
 */
public class A260116 extends GfSequence {

  /** Construct the sequence. */
  public A260116() {
    super(0, SQ.add(SQ.one(), Series.createSum("x^k*(1 + x^(k-1))^k + x^(k^2)/(1 + x^(k+1))^k", 1)));
  }
}

