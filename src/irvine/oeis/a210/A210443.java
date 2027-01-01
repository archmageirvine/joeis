package irvine.oeis.a210;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A210443 G.f.: Sum_{n&gt;=0} x^n * (1 + n^2*x)^n / (1 + x + n^2*x^2)^n.
 * @author Gregory Morse
 */
public class A210443 extends GfSequence {

  /** Construct the sequence. */
  public A210443() {
    super(0, Series.createSum("x^k*((1+k^2*x)/(1+x+k^2*x^2))^k", 0));
  }
}
