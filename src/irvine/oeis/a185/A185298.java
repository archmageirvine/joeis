package irvine.oeis.a185;

import irvine.oeis.gf.EgfSequence;

/**
 * A185298 Expansion of e.g.f. x*exp(x)*exp(x*exp(x)).
 *
 * E.g.f.: x*exp(x)*exp(x*exp(x))
 * @author Georg Fischer
 */
public class A185298 extends EgfSequence {

  /** Construct the sequence. */
  public A185298() {
    super(0, "(x*exp(x))*exp((x*exp(x)))");
  }
}
