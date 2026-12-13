package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;

/**
 * A251912 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 2 or 7.
 * @author Gregory Morse
 */
public class A251912 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A251912() {
    super(1, 3, 3, 4, 0x37b, 0x37b, 0x37b, 0x37b);
  }
}
