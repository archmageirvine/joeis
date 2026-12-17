package irvine.oeis.a255;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A255228 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 and no antidiagonal sum 0 and no row sum 2 and no column sum 2.
 * @author Gregory Morse
 */
public class A255228 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A255228() {
    super(2, 0b1011, 0b1011, 0b1110, 0b1110);
  }
}
