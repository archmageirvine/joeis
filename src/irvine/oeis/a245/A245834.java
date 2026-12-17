package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245834 E.g.f.: exp( x*(1 + exp(3*x)) ).
 *
 * E.g.f.: exp( x*(1 + exp(3*x)) )
 * @author Georg Fischer
 */
public class A245834 extends EgfSequence {

  /** Construct the sequence. */
  public A245834() {
    super(0, "exp((x*(1+exp((3*x)))))");
  }
}
