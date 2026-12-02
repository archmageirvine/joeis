package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;

/**
 * A252447 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum less than 3.
 * @author Gregory Morse
 */
public class A252447 extends LocalLineSumArray {

  /** Construct the sequence. */
  public A252447() {
    super(1, 3, 3, 3, 0b111, 0b111, 0b111, 0b111);
  }
}
