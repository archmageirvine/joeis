package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333818 G.f.: Sum_{k&gt;=1} x^(k*(3*k - 2)) / (1 - x^(6*k)).
 * @author Gregory Morse
 */
public class A333818 extends GfSequence {

  /** Construct the sequence. */
  public A333818() {
    super(1, Series.createSum("x^(k*(3*k-2))/(1-x^(6*k))", 1));
  }
}
