package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292907 E.g.f.: exp(x^2 * exp(-x)).
 *
 * E.g.f.: exp(x^2 * exp(-x))
 * @author Georg Fischer
 */
public class A292907 extends EgfSequence {

  /** Construct the sequence. */
  public A292907() {
    super(0, "exp(((x^2)*exp((-x))))");
  }
}
