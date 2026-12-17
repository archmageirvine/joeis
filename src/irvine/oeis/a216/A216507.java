package irvine.oeis.a216;

import irvine.oeis.gf.EgfSequence;

/**
 * A216507 E.g.f. exp( x^2 * exp(x) ).
 *
 * E.g.f.: exp( x^2 * exp(x) )
 * @author Georg Fischer
 */
public class A216507 extends EgfSequence {

  /** Construct the sequence. */
  public A216507() {
    super(0, "exp(((x^2)*exp(x)))");
  }
}
