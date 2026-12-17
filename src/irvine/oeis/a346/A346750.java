package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346750 Expansion of e.g.f. log( 1 + x^2 * exp(x) / 2 ).
 *
 * E.g.f.: log( 1 + x^2 * exp(x) / 2 )
 * @author Georg Fischer
 */
public class A346750 extends EgfSequence {

  /** Construct the sequence. */
  public A346750() {
    super(0, "log((1+(((x^2)*exp(x))/2)))");
  }
}
