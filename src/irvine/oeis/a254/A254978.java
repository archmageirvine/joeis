package irvine.oeis.a254;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A254978 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 or 1 and no antidiagonal sum 0 or 1 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A254978 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A254978() {
    super(2, 0b1110, 0b1110, 0b1100, 0b1100);
  }
}
