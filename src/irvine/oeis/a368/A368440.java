package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368440 Expansion of e.g.f. exp(x) / (3 - 2*exp(3*x)).
 * @author Georg Fischer
 */
public class A368440 extends EgfSequence {

  /** Construct the sequence. */
  public A368440() {
    super(0, "exp(x)/((3*x^0)-((2*x^0)*exp((3*x))))");
  }
}
