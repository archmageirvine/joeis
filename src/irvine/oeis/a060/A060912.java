package irvine.oeis.a060;

import irvine.oeis.gf.EgfSequence;

/**
 * A060912 E.g.f.: exp(x*exp(x*exp(x*exp(x*exp(x)))) + 1/2*x^2*exp(x*exp(x*exp(x*exp(x))))^2).
 *
 * E.g.f.: exp(x*exp(x*exp(x*exp(x*exp(x)))) + 1/2*x^2*exp(x*exp(x*exp(x*exp(x))))^2)
 * @author Georg Fischer
 */
public class A060912 extends EgfSequence {

  /** Construct the sequence. */
  public A060912() {
    super(0, "exp(((x*exp((x*exp((x*exp((x*exp(x))))))))+(((1/2)*(x^2))*(exp((x*exp((x*exp((x*exp(x)))))))^2))))");
  }
}
