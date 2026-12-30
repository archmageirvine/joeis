package irvine.oeis.a010;

import irvine.oeis.SquareIsingSeries;

/**
 * A010109 Partition function coefficients for square lattice spin 5/2 Ising model.
 * @author Gregory Morse
 */
public class A010109 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A010109() {
    super(5, Quantity.PARTITION, 126);
  }
}
