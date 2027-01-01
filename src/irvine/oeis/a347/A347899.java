package irvine.oeis.a347;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A347899 E.g.f.: Product_{k&gt;=1} (1 + x^k)^(cos(x)/k).
 * @author Gregory Morse
 */
public class A347899 extends EgfSequence {

  /** Construct the sequence. */
  public A347899() {
    super(0, Series.createProduct("exp(cos(x)*log(1+x^k)/k)", 1));
  }
}
