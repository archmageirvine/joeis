package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010104 Spontaneous magnetization coefficients for square lattice spin 3 Ising model.
 * @author Gregory Morse
 */
public class A010104 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010104() {
    super(6, Quantity.MAGNETIZATION);
  }
}
