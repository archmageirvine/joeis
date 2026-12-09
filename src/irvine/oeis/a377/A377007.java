package irvine.oeis.a377;

import irvine.oeis.RowMultisetMatrix;
import irvine.oeis.triangle.LambdaArray;

/**
 * A377007 Array read by antidiagonals: T(n,k) is the number of inequivalent 2*n X 2*k binary matrices with all row sums k and column sums n up to permutations of rows and columns.
 * sums k and column sums n up to permutations of rows and columns.
 * @author Gregory Morse
 */
public class A377007 extends LambdaArray {

  /** Construct the sequence. */
  public A377007() {
    super(0, 0, 0, -1, RowMultisetMatrix.binary());
  }
}
