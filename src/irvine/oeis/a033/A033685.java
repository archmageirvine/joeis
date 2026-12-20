package irvine.oeis.a033;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A033685 Theta series of hexagonal lattice A_2 with respect to deep hole.
 * @author Sean A. Irvine
 */
public class A033685 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A033685() {
    super(0, "3*x*A010815(x^9)^3/A010815(x^3)");
  }
}
