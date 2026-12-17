package irvine.oeis.a245;

import irvine.oeis.gf.EgfSequence;

/**
 * A245835 E.g.f.: exp( x*(2 + exp(3*x)) ).
 *
 * E.g.f.: exp( x*(2 + exp(3*x)) )
 * @author Georg Fischer
 */
public class A245835 extends EgfSequence {

  /** Construct the sequence. */
  public A245835() {
    super(0, "exp((x*(2+exp((3*x)))))");
  }
}
