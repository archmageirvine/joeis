package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252039 T(n,k)=Number of (n+2)X(k+2) 0..4 arrays with every 3X3 subblock row and column sum nonprime and every diagonal and antidiagonal sum prime.
 * @author Gregory Morse
 */
public class A252039 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252039() {
    super(5, 0b1011101010011, 0b1011101010011, 0b100010101100, 0b100010101100);
  }
}
