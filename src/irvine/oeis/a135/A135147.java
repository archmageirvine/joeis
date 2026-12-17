package irvine.oeis.a135;

import irvine.oeis.gf.EgfSequence;

/**
 * A135147 A binomial recursion : a(n) = p(n) (see formula).
 *
 * E.g.f.: (1 - exp(x)) * (2*x - 1 - exp(x)) / (2*(2 - exp(x))^2)
 * @author Georg Fischer
 */
public class A135147 extends EgfSequence {

  /** Construct the sequence. */
  public A135147() {
    super(1, "((1-exp(x))*(((2*x)-1)-exp(x)))/(2*((2-exp(x))^2))");
  }
}
