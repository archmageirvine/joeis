package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;

/**
 * A251989 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 1 or 5.
 * @author Gregory Morse
 */
public class A251989 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A251989() {
    super(1, 3, 3, 3, 0x5d, 0x5d, 0x5d, 0x5d);
  }
}
