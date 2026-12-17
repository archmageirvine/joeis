package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368323 Expansion of e.g.f. exp(3*x) / (4 - 3*exp(x)).
 * @author Georg Fischer
 */
public class A368323 extends EgfSequence {

  /** Construct the sequence. */
  public A368323() {
    super(0, "exp((3*x))/((4*x^0)-((3*x^0)*exp(x)))");
  }
}
