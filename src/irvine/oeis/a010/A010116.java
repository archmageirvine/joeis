package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010116 Magnetic susceptibility coefficients for square lattice spin 2 Ising model.
 * @author Gregory Morse
 */
public class A010116 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010116() {
    super(4, Quantity.SUSCEPTIBILITY, 119);
  }
}
