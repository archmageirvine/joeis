package irvine.oeis.a090;

import irvine.oeis.gf.EgfSequence;

/**
 * A090136 E.g.f.: exp(1-(-2+3*(1-3*x)^(1/3))^(1/3)).
 *
 * E.g.f.: exp(1-(-2+3*(1-3*x)^(1/3))^(1/3))
 * @author Georg Fischer
 */
public class A090136 extends EgfSequence {

  /** Construct the sequence. */
  public A090136() {
    super(1, "exp((1-exp((log(((-2)+(3*exp((log((1-(3*x)))*(1/3))))))*(1/3)))))");
  }
}
