package irvine.oeis.a030;

import irvine.oeis.SquareIsingSeries;

/**
 * A030122 Specific heat coefficients for square lattice spin 3 Ising model.
 * @author Gregory Morse
 */
public class A030122 extends SquareIsingSeries {

  /** Construct the sequence. */
  public A030122() {
    super(6, Quantity.HEAT);
  }
}
