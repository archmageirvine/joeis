package irvine.oeis.a135;

import irvine.oeis.gf.EgfSequence;

/**
 * A135148 A binomial recursion: a(n) = q(n) (see formula).
 *
 * E.g.f.: (1 - exp(x)) * (exp(x) - 2*x - 1) / (2*(2 - exp(x))^2)
 * @author Georg Fischer
 */
public class A135148 extends EgfSequence {

  /** Construct the sequence. */
  public A135148() {
    super(1, "((1-exp(x))*((exp(x)-(2*x))-1))/(2*((2-exp(x))^2))");
  }
}
