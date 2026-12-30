package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010114 Specific heat coefficients for square lattice spin 5/2 Ising model.
 * @author Gregory Morse
 */
public class A010114 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010114() {
    super(5, Quantity.HEAT, 126);
  }
}
