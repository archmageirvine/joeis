package irvine.oeis.a163;

import irvine.oeis.gf.EgfSequence;

/**
 * A163982 Real part of the coefficient [x^n] of the expansion of (1+i)/(1-i*exp(x)) - 1 multiplied by 2*n!, where i is the imaginary unit.
 *
 * E.g.f.: (-2)*exp(x/2)*cosh(x/2)/cosh(x)
 * @author Georg Fischer
 */
public class A163982 extends EgfSequence {

  /** Construct the sequence. */
  public A163982() {
    super(0, "(((-2)*exp((x/2)))*cosh((x/2)))/cosh(x)");
  }
}
