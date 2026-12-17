package irvine.oeis.a255;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A255783 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum 1 and no antidiagonal sum 1 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A255783 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A255783() {
    super(2, 0b1110, 0b1110, 0b1101, 0b1101);
  }
}
