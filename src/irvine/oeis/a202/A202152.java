package irvine.oeis.a202;

import irvine.oeis.gf.EgfSequence;

/**
 * A202152 Expansion of e.g.f.: exp(x*(1+x)^x).
 *
 * E.g.f.: exp(x*(1+x)^x)
 * @author Georg Fischer
 */
public class A202152 extends EgfSequence {

  /** Construct the sequence. */
  public A202152() {
    super(0, "exp((x*exp((log((1+x))*x))))");
  }
}
