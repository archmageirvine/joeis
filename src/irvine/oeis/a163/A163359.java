package irvine.oeis.a163;

import irvine.oeis.triangle.Transpose;

/**
 * A163359 Hilbert curve in N x N grid, starting downwards from the top-left corner, listed by descending antidiagonals.
 * @author Gregory Morse
 */
public class A163359 extends Transpose {

  /** Construct the sequence. */
  public A163359() {
    super(new A163357());
  }
}
