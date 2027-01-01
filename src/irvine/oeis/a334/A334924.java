package irvine.oeis.a334;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A334924 G.f.: Sum_{k&gt;=1} x^(k^2*(k + 1)/2) / (1 - x^(k^2*(k + 1)/2)).
 * @author Gregory Morse
 */
public class A334924 extends GfSequence {

  /** Construct the sequence. */
  public A334924() {
    super(1, Series.createSum("x^(k^2*(k+1)/2)/(1-x^(k^2*(k+1)/2))", 1));
  }
}
