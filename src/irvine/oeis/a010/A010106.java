package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010106 Spontaneous magnetization coefficients for square lattice spin 5/2 Ising model.
 * @author Gregory Morse
 */
public class A010106 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010106() {
    super(5, Quantity.MAGNETIZATION, 126);
  }
}
