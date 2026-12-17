package irvine.oeis.a258;

import irvine.oeis.array.SpacedDiagonalSums;

/**
 * A258681 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum.
 * @author Gregory Morse
 */
public class A258681 extends SpacedDiagonalSums {

  /** Construct the sequence. */
  public A258681() {
    super(2, true);
  }
}
