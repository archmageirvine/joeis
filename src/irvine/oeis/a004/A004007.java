package irvine.oeis.a004;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004007 Theta series of E_6 lattice.
 * @author Sean A. Irvine
 */
public class A004007 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A004007() {
    super(0, "A010815(x)^9/A010815(x^3)^3+81*x*A010815(x^3)^9/A010815(x)^3");
  }
}
