package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010119 Magnetic susceptibility coefficients for square lattice spin 5/2 Ising model.
 * @author Gregory Morse
 */
public class A010119 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010119() {
    super(5, Quantity.SUSCEPTIBILITY, 126);
  }
}
