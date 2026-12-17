package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368324 Expansion of e.g.f. exp(4*x) / (4 - 3*exp(x)).
 * @author Georg Fischer
 */
public class A368324 extends EgfSequence {

  /** Construct the sequence. */
  public A368324() {
    super(0, "exp((4*x))/((4*x^0)-((3*x^0)*exp(x)))");
  }
}
