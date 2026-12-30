package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010117 Magnetic susceptibility coefficients for square lattice spin 3 Ising model.
 * @author Gregory Morse
 */
public class A010117 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010117() {
    super(6, Quantity.SUSCEPTIBILITY);
  }
}
