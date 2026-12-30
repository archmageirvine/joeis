package irvine.oeis.a056;

import irvine.oeis.SquareIsingSeries;

/**
 * A056620 Partition function coefficients for square lattice spin 3 Ising model.
 * @author Gregory Morse
 */
public class A056620 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A056620() {
    super(6, Quantity.PARTITION);
  }
}
