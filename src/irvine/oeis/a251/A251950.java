package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A251950 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum prime and every diagonal and antidiagonal sum nonprime.
 * @author Gregory Morse
 */
public class A251950 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A251950() {
    super(4, 0b10101100, 0b10101100, 0b1101010011, 0b1101010011);
  }
}
