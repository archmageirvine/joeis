package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337062 E.g.f.: exp(1 + x^2/2 - exp(x)).
 *
 * E.g.f.: exp(1 + x^2/2 - exp(x))
 * @author Georg Fischer
 */
public class A337062 extends EgfSequence {

  /** Construct the sequence. */
  public A337062() {
    super(0, "exp(((1+((x^2)/2))-exp(x)))");
  }
}
