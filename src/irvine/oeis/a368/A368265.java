package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368265 Expansion of e.g.f. exp(2*x) / (1 - x*exp(x)).
 * @author Georg Fischer
 */
public class A368265 extends EgfSequence {

  /** Construct the sequence. */
  public A368265() {
    super(0, "exp((2*x))/(1-(x*exp(x)))");
  }
}
