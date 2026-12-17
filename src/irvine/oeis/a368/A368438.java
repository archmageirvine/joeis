package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368438 Expansion of e.g.f. exp(x) / (3 - 2*exp(2*x)).
 * @author Georg Fischer
 */
public class A368438 extends EgfSequence {

  /** Construct the sequence. */
  public A368438() {
    super(0, "exp(x)/((3*x^0)-((2*x^0)*exp((2*x))))");
  }
}
