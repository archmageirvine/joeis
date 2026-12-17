package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368441 Expansion of e.g.f. exp(x) / (4 - 3*exp(3*x)).
 * @author Georg Fischer
 */
public class A368441 extends EgfSequence {

  /** Construct the sequence. */
  public A368441() {
    super(0, "exp(x)/((4*x^0)-((3*x^0)*exp((3*x))))");
  }
}
