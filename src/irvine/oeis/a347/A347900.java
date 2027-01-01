package irvine.oeis.a347;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A347900 E.g.f.: Product_{k&gt;=1} (1 + x^k)^(tan(x)/k).
 * @author Gregory Morse
 */
public class A347900 extends EgfSequence {

  /** Construct the sequence. */
  public A347900() {
    super(0, Series.createProduct("exp(tan(x)*log(1+x^k)/k)", 1));
  }
}
