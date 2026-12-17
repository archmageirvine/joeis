package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252423 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 0 2 5 6 or 7 and every 3X3 diagonal and antidiagonal sum equal to 0 2 5 6 or 7.
 * @author Gregory Morse
 */
public class A252423 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252423() {
    super(4, 0b1100011010, 0b1100011010, 0b11100101, 0b11100101);
  }
}
