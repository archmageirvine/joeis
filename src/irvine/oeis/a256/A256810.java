package irvine.oeis.a256;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A256810 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 and no antidiagonal sum 0 and no row sum 0 or 1 and no column sum 0 or 1.
 * @author Gregory Morse
 */
public class A256810 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A256810() {
    super(2, 0b1100, 0b1100, 0b1110, 0b1110);
  }
}
