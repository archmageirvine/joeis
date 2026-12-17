package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279361 Exponential transform of the triangular numbers.
 *
 * E.g.f.: exp(exp(x)*x*(x+2)/2)
 * @author Georg Fischer
 */
public class A279361 extends EgfSequence {

  /** Construct the sequence. */
  public A279361() {
    super(0, "exp((((exp(x)*x)*(x+2))/2))");
  }
}
