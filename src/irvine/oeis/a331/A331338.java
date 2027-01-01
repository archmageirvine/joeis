package irvine.oeis.a331;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A331338 E.g.f.: Sum_{k&gt;=1} (1 - sech(x^k)) (even powers only).
 * @author Gregory Morse
 */
public class A331338 extends EgfSequence {

  /** Construct the sequence. */
  public A331338() {
    super(1, 2, Series.createSum("1-1/cosh(x^k)", 1));
  }
}
