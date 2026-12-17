package irvine.oeis.a194;

import irvine.oeis.gf.EgfSequence;

/**
 * A194006 E.g.f.: exp( exp(3*x) - 2*exp(2*x) + 2*exp(x) - 1 ).
 *
 * E.g.f.: exp( exp(3*x) - 2*exp(2*x) + 2*exp(x) - 1 )
 * @author Georg Fischer
 */
public class A194006 extends EgfSequence {

  /** Construct the sequence. */
  public A194006() {
    super(0, "exp((((exp((3*x))-(2*exp((2*x))))+(2*exp(x)))-1))");
  }
}
