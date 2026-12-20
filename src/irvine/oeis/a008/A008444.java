package irvine.oeis.a008;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A008444 Theta series of A_4 lattice.
 * @author Sean A. Irvine
 */
public class A008444 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A008444() {
    super(0, "A010815(x)^5/A010815(x^5)+25*x*A010815(x^5)^5/A010815(x)");
  }
}
