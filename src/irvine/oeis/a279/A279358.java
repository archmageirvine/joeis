package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279358 Exponential transform of the cubes A000578.
 *
 * E.g.f.: exp(exp(x)*(x+3*x^2+x^3))
 * @author Georg Fischer
 */
public class A279358 extends EgfSequence {

  /** Construct the sequence. */
  public A279358() {
    super(0, "exp((exp(x)*((x+(3*x^2))+(x^3))))");
  }
}
