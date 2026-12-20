package irvine.oeis.a008;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A008409 Theta series of 16-dimensional Barnes-Wall lattice.
 * @author Sean A. Irvine
 */
public class A008409 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A008409() {
    super(0, "A010815(x)^32/A010815(x^2)^16+32*x*(A010815(x)*A010815(x^2))^8+4096*x^2*A010815(x^2)^32/A010815(x)^16");
  }
}
