package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252157 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 0 1 3 6 or 7 and every 3X3 diagonal and antidiagonal sum equal to 0 1 3 6 or 7.
 * @author Gregory Morse
 */
public class A252157 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252157() {
    super(4, 0b1100110100, 0b1100110100, 0b11001011, 0b11001011);
  }
}
