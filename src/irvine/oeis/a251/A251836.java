package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;

/**
 * A251836 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 3 4 5 or 6.
 * @author Gregory Morse
 */
public class A251836 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A251836() {
    super(1, 3, 3, 4, 0x387, 0x387, 0x387, 0x387);
  }
}
