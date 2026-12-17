package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368319 Expansion of e.g.f. exp(2*x) / (3 - 2*exp(x)).
 * @author Georg Fischer
 */
public class A368319 extends EgfSequence {

  /** Construct the sequence. */
  public A368319() {
    super(0, "exp((2*x))/((3*x^0)-((2*x^0)*exp(x)))");
  }
}
