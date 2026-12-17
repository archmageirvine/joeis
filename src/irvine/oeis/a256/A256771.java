package irvine.oeis.a256;

import irvine.oeis.array.SpacedDiagonalSums;

/**
 * A256771 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum.
 * @author Gregory Morse
 */
public class A256771 extends SpacedDiagonalSums {

  /** Construct the sequence. */
  public A256771() {
    super(2, false);
  }
}
