package irvine.oeis.a339;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A339352 G.f.: Product_{k&gt;=1} (1 + (-x)^(k^2) / (1 + x^k)).
 * @author Gregory Morse
 */
public class A339352 extends GfSequence {

  /** Construct the sequence. */
  public A339352() {
    super(0, Series.createProduct("1+(-x)^(k^2)/(1+x^k)", 1));
  }
}
