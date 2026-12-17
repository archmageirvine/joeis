package irvine.oeis.a193;

import irvine.oeis.gf.EgfSequence;

/**
 * A193425 Expansion of e.g.f.: (1 - 2*x)^(-1/(1-x)).
 *
 * E.g.f.: (1 - 2*x)^(-1/(1-x))
 * @author Georg Fischer
 */
public class A193425 extends EgfSequence {

  /** Construct the sequence. */
  public A193425() {
    super(0, "exp((log((1-(2*x)))*(-(1/(1-x)))))");
  }
}
