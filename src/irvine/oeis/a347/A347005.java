package irvine.oeis.a347;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A347005 E.g.f.: Product_{k&gt;=1} 1 / (1 - exp(x) * x^k / k!).
 * @author Gregory Morse
 */
public class A347005 extends EgfSequence {

  /** Construct the sequence. */
  public A347005() {
    super(0, Series.createProduct("1/(1-exp(x)*x^k/k!)", 1));
  }
}
