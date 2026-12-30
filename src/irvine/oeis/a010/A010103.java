package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010103 Spontaneous magnetization coefficients for square lattice spin 2 Ising model.
 * @author Gregory Morse
 */
public class A010103 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010103() {
    super(4, Quantity.MAGNETIZATION, 119);
  }
}
