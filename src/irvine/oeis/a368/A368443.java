package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368443 Expansion of e.g.f. exp(-x) / (4 - 3*exp(2*x)).
 * @author Georg Fischer
 */
public class A368443 extends EgfSequence {

  /** Construct the sequence. */
  public A368443() {
    super(0, "exp((0-x))/(4-(3*exp((2*x))))");
  }
}
