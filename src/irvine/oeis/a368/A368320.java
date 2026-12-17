package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368320 Expansion of e.g.f. exp(3*x) / (3 - 2*exp(x)).
 * @author Georg Fischer
 */
public class A368320 extends EgfSequence {

  /** Construct the sequence. */
  public A368320() {
    super(0, "exp((3*x))/((3*x^0)-((2*x^0)*exp(x)))");
  }
}
