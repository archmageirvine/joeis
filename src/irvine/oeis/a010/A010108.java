package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010108 Partition function coefficients for square lattice spin 2 Ising model.
 * @author Gregory Morse
 */
public class A010108 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010108() {
    super(4, Quantity.PARTITION, 119);
  }
}
