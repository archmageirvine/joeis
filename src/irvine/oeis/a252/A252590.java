package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;

/**
 * A252590 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 0 1 2 7 8 or 9.
 * @author Gregory Morse
 */
public class A252590 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A252590() {
    super(1, 3, 3, 4, 0x78, 0x78, 0x78, 0x78);
  }
}
