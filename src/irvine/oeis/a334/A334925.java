package irvine.oeis.a334;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A334925 G.f.: Sum_{k&gt;=1} x^(k*(k^2 + 1)/2) / (1 - x^(k*(k^2 + 1)/2)).
 * @author Gregory Morse
 */
public class A334925 extends GfSequence {

  /** Construct the sequence. */
  public A334925() {
    super(1, Series.createSum("x^(k*(k^2+1)/2)/(1-x^(k*(k^2+1)/2))", 1));
  }
}
