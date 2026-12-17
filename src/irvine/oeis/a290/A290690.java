package irvine.oeis.a290;

import irvine.oeis.gf.EgfSequence;

/**
 * A290690 E.g.f.: exp(Sum_{k&gt;=1} (k-1)^3*x^k).
 *
 * E.g.f.: exp(x^2*(1 + 4*x + x^2)/(1-x)^4)
 * @author Georg Fischer
 */
public class A290690 extends EgfSequence {

  /** Construct the sequence. */
  public A290690() {
    super(0, "exp((((x^2)*((1+(4*x))+(x^2)))/((1-x)^4)))");
  }
}
