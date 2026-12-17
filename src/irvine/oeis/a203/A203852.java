package irvine.oeis.a203;

import irvine.oeis.gf.EgfSequence;

/**
 * A203852 Expansion of e.g.f. exp( Integral -log(1-x) dx ).
 *
 * E.g.f.: exp(x)*(1-x)^(1-x)
 * @author Georg Fischer
 */
public class A203852 extends EgfSequence {

  /** Construct the sequence. */
  public A203852() {
    super(0, "exp(x)*exp((log((1-x))*(1-x)))");
  }
}
