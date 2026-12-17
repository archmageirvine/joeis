package irvine.oeis.a216;

import irvine.oeis.gf.EgfSequence;

/**
 * A216689 Expansion of e.g.f. exp( x * exp(x)^2 ).
 *
 * E.g.f.: exp( x * exp(x)^2 )
 * @author Georg Fischer
 */
public class A216689 extends EgfSequence {

  /** Construct the sequence. */
  public A216689() {
    super(0, "exp((x*(exp(x)^2)))");
  }
}
