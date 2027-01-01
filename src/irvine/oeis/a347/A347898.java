package irvine.oeis.a347;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A347898 E.g.f.: Product_{k&gt;=1} (1 + x^k)^(sin(x)/k).
 * @author Gregory Morse
 */
public class A347898 extends EgfSequence {

  /** Construct the sequence. */
  public A347898() {
    super(0, Series.createProduct("exp(sin(x)*log(1+x^k)/k)", 1));
  }
}
