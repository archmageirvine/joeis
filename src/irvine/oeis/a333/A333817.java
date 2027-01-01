package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333817 G.f.: Sum_{k&gt;=1} x^(k*(5*k - 3)/2) / (1 - x^(5*k)).
 * @author Gregory Morse
 */
public class A333817 extends GfSequence {

  /** Construct the sequence. */
  public A333817() {
    super(1, Series.createSum("x^(k*(5*k-3)/2)/(1-x^(5*k))", 1));
  }
}
