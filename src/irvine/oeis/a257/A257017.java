package irvine.oeis.a257;

import irvine.oeis.array.SpacedDiagonalSums;

/**
 * A257017 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum.
 * @author Gregory Morse
 */
public class A257017 extends SpacedDiagonalSums {

  /** Construct the sequence. */
  public A257017() {
    super(3, true);
  }
}
