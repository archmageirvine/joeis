package irvine.oeis.a081;

import irvine.oeis.gf.EgfSequence;

/**
 * A081096 Taylor coefficients at x=0 of exp(exp(x^3/3+x^2/2)-1).
 *
 * E.g.f.: exp(exp(x^3/3+x^2/2)-1)
 * @author Georg Fischer
 */
public class A081096 extends EgfSequence {

  /** Construct the sequence. */
  public A081096() {
    super(0, "exp((exp((((x^3)/3)+((x^2)/2)))-1))");
  }
}
