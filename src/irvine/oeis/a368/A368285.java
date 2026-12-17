package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368285 Expansion of e.g.f. exp(2*x) / (1 + 2*log(1 - x)).
 * @author Georg Fischer
 */
public class A368285 extends EgfSequence {

  /** Construct the sequence. */
  public A368285() {
    super(0, "exp((2*x))/(1+((2*x^0)*log((1-x))))");
  }
}
