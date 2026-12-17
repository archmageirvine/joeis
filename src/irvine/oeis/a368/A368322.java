package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368322 Expansion of e.g.f. exp(2*x) / (4 - 3*exp(x)).
 * @author Georg Fischer
 */
public class A368322 extends EgfSequence {

  /** Construct the sequence. */
  public A368322() {
    super(0, "exp((2*x))/((4*x^0)-((3*x^0)*exp(x)))");
  }
}
