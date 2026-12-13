package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;

/**
 * A251909 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 4 or 5.
 * @author Gregory Morse
 */
public class A251909 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A251909() {
    super(1, 3, 3, 4, 0x3cf, 0x3cf, 0x3cf, 0x3cf);
  }
}
