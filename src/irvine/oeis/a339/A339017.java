package irvine.oeis.a339;
// manually egfsi_old/egf at 2026-12-08 

import irvine.oeis.gf.EgfSequence;

/**
 * A339017 E.g.f.: exp(2 * (exp(x) - 1 - x - x^2 / 2 - x^3 / 6)).
 * @author Teherba Rabochaya
 */
public class A339017 extends EgfSequence {

  /** Construct the sequence. */
  public A339017() {
    super(0, "exp(2*(exp(x)-1-x-x^2/2-x^3/6))");
  }
}
