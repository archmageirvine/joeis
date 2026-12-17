package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368321 Expansion of e.g.f. exp(4*x) / (3 - 2*exp(x)).
 * @author Georg Fischer
 */
public class A368321 extends EgfSequence {

  /** Construct the sequence. */
  public A368321() {
    super(0, "exp((4*x))/((3*x^0)-((2*x^0)*exp(x)))");
  }
}
