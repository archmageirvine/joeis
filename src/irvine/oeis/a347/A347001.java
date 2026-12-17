package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347001 Expansion of e.g.f. exp( log(1 - x)^2 / 2 ).
 *
 * E.g.f.: exp( log(1 - x)^2 / 2 )
 * @author Georg Fischer
 */
public class A347001 extends EgfSequence {

  /** Construct the sequence. */
  public A347001() {
    super(0, "exp(((log((1-x))^2)/2))");
  }
}
