package irvine.oeis.a255;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A255149 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 and no antidiagonal sum 0 and no row sum 1 and no column sum 1.
 * @author Gregory Morse
 */
public class A255149 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A255149() {
    super(2, 0b1101, 0b1101, 0b1110, 0b1110);
  }
}
