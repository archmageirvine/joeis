package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252433 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 0 2 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 0 2 4 6 or 7.
 * @author Gregory Morse
 */
public class A252433 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252433() {
    super(4, 0b11010101, 0b1100101010, 0b11010101, 0b1100101010);
  }
}
