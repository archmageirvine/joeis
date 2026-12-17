package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252260 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 0 2 3 6 or 7 and every 3X3 diagonal and antidiagonal sum equal to 0 2 3 6 or 7.
 * @author Gregory Morse
 */
public class A252260 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252260() {
    super(4, 0b1100110010, 0b1100110010, 0b11001101, 0b11001101);
  }
}
