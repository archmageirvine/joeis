package irvine.oeis.a229;

import irvine.oeis.gf.EgfSequence;

/**
 * A229558 E.g.f.: exp(x) / (2 - exp(4*x))^(1/4).
 *
 * E.g.f.: exp(x) / (2 - exp(4*x))^(1/4)
 * @author Georg Fischer
 */
public class A229558 extends EgfSequence {

  /** Construct the sequence. */
  public A229558() {
    super(0, "exp(x)/exp((log((2-exp((4*x))))*(1/4)))");
  }
}
