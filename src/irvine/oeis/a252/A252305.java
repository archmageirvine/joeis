package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;

/**
 * A252305 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 0 1 3 6 or 7 and every 3X3 column and antidiagonal sum not equal to 0 1 3 6 or 7.
 * @author Gregory Morse
 */
public class A252305 extends SparseLocalLineSumArray {

  /** Construct the sequence. */
  public A252305() {
    super(1, 3, 3, 4, 0b11001011, 0b1100110100, 0b11001011, 0b1100110100);
  }
}
