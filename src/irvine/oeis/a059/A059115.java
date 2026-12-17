package irvine.oeis.a059;

import irvine.oeis.gf.EgfSequence;

/**
 * A059115 Expansion of e.g.f.: ((1-x)/(1-2*x))*exp(x/(1-x)).
 *
 * E.g.f.: ((1-x)/(1-2*x))*exp(x/(1-x))
 * @author Georg Fischer
 */
public class A059115 extends EgfSequence {

  /** Construct the sequence. */
  public A059115() {
    super(0, "((1-x)/(1-(2*x)))*exp((x/(1-x)))");
  }
}
