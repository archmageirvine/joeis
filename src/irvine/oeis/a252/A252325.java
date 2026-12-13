package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;

/**
 * A252325 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 3 or 6.
 * @author Gregory Morse
 */
public class A252325 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A252325() {
    super(1, 3, 3, 4, 0x3b7, 0x3b7, 0x3b7, 0x3b7);
  }
}
