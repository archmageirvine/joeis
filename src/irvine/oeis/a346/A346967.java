package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346967 E.g.f.: exp( exp(x + x^2/2) - 1 ).
 *
 * E.g.f.: exp( exp(x + x^2/2) - 1 )
 * @author Georg Fischer
 */
public class A346967 extends EgfSequence {

  /** Construct the sequence. */
  public A346967() {
    super(0, "exp((exp((x+((x^2)/2)))-1))");
  }
}
