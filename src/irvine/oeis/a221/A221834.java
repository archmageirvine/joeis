package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A221834 G.f.: Sum_{n&gt;=1} x^n * (1-x^n)^(n-1) / (1-x)^(n-1).
 * @author Gregory Morse
 */
public class A221834 extends GfSequence {

  /** Construct the sequence. */
  public A221834() {
    super(1, Series.createSum("x^k*((1-x^k)/(1-x))^(k-1)", 1));
  }
}
