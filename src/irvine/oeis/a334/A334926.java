package irvine.oeis.a334;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A334926 G.f.: Sum_{k&gt;=1} x^(k*(2*k^2 + 1)/3) / (1 - x^(k*(2*k^2 + 1)/3)).
 * @author Gregory Morse
 */
public class A334926 extends GfSequence {

  /** Construct the sequence. */
  public A334926() {
    super(1, Series.createSum("x^(k*(2*k^2+1)/3)/(1-x^(k*(2*k^2+1)/3))", 1));
  }
}
