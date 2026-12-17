package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A251876 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not 2 4 5 or 7 and every diagonal and antidiagonal sum 2 4 5 or 7.
 * @author Gregory Morse
 */
public class A251876 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A251876() {
    super(4, 0b1101001011, 0b1101001011, 0b10110100, 0b10110100);
  }
}
