package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010112 Specific heat coefficients for square lattice spin 2 Ising model.
 * @author Gregory Morse
 */
public class A010112 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010112() {
    super(4, Quantity.HEAT, 119);
  }
}
