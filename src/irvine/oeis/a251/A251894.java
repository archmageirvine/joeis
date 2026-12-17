package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A251894 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not 2 3 6 or 7 and every diagonal and antidiagonal sum 2 3 6 or 7.
 * @author Gregory Morse
 */
public class A251894 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A251894() {
    super(4, 0b1100110011, 0b1100110011, 0b11001100, 0b11001100);
  }
}
