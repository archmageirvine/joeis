package irvine.oeis.a005;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005129 Theta series of {E_6}* lattice.
 * @author Sean A. Irvine
 */
public class A005129 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A005129() {
    super(0, "A010815(x)^9/A010815(x^3)^3+9*x*A010815(x^3)^9/A010815(x)^3");
  }
}
