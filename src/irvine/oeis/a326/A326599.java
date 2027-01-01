package irvine.oeis.a326;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A326599 G.f.: Sum_{n&gt;=0} x^n * (1 + x^n)^n / (1 - x*(1 + x^n))^(n+1).
 * @author Gregory Morse
 */
public class A326599 extends GfSequence {

  /** Construct the sequence. */
  public A326599() {
    super(0, Series.createSum("x^k*(1+x^k)^k/(1-x*(1+x^k))^(k+1)", 0));
  }
}
