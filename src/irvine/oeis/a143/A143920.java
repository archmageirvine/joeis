package irvine.oeis.a143;

import irvine.oeis.gf.EgfSequence;

/**
 * A143920 E.g.f. satisfies: A(x) = 1 + x*exp(2*Integral A(x) dx).
 *
 * E.g.f.: (1+exp(2*x)) / (1+exp(2*x)*(1-2*x))
 * @author Georg Fischer
 */
public class A143920 extends EgfSequence {

  /** Construct the sequence. */
  public A143920() {
    super(0, "(1+exp((2*x)))/(1+(exp((2*x))*(1-(2*x))))");
  }
}
