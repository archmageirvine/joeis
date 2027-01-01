package irvine.oeis.a397;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A397094 Numerators of coefficients in expansion of Product_{k&gt;=1} (1+x^k)^(k/2).
 * @author Gregory Morse
 */
public class A397094 extends GfSequence {

  /** Construct the sequence. */
  public A397094() {
    super(0, Series.createProduct("exp(k*log(1+x^k)/2)", 1));
  }
}
