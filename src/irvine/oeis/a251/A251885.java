package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A251885 T(n,k)=Number of (n+2)X(k+2) 0..4 arrays with every 3X3 subblock row and column sum prime and every diagonal and antidiagonal sum nonprime.
 * @author Gregory Morse
 */
public class A251885 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A251885() {
    super(5, 0b100010101100, 0b100010101100, 0b1011101010011, 0b1011101010011);
  }
}
