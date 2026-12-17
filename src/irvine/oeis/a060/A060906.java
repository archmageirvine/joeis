package irvine.oeis.a060;

import irvine.oeis.gf.EgfSequence;

/**
 * A060906 E.g.f.: exp(x*exp(x) + 1/3*x^3*exp(x)^3).
 *
 * E.g.f.: exp(x*exp(x)+1/3*x^3*exp(x)^3)
 * @author Georg Fischer
 */
public class A060906 extends EgfSequence {

  /** Construct the sequence. */
  public A060906() {
    super(0, "exp(((x*exp(x))+(((1/3)*x^3)*(exp(x)^3))))");
  }
}
