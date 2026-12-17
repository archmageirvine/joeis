package irvine.oeis.a319;

import irvine.oeis.gf.EgfSequence;

/**
 * A319360 Expansion of e.g.f. (1 + x)*exp(log(1 + x)^2/2).
 *
 * E.g.f.: (1 + x)*exp(log(1 + x)^2/2)
 * @author Georg Fischer
 */
public class A319360 extends EgfSequence {

  /** Construct the sequence. */
  public A319360() {
    super(0, "(1+x)*exp(((log((1+x))^2)/2))");
  }
}
