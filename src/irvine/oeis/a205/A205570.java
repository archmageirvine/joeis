package irvine.oeis.a205;

import irvine.oeis.gf.EgfSequence;

/**
 * A205570 E.g.f.: 1/sqrt(1+x^2 - 2*x*cosh(x)).
 *
 * E.g.f.: 1/sqrt(1+x^2 - 2*x*cosh(x))
 * @author Georg Fischer
 */
public class A205570 extends EgfSequence {

  /** Construct the sequence. */
  public A205570() {
    super(0, "1/sqrt(((1+x^2)-((2*x)*cosh(x))))");
  }
}
