package irvine.oeis.a333;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A333810 G.f.: Sum_{k&gt;=1} (-1)^(k + 1) * k * x^(k*(k + 1)) / (1 - x^k).
 * @author Gregory Morse
 */
public class A333810 extends GfSequence {

  /** Construct the sequence. */
  public A333810() {
    super(1, Series.createSum("(-1)^(k+1)*k*x^(k*(k+1))/(1-x^k)", 1));
  }
}
