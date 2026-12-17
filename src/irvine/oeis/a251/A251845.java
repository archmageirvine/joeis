package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A251845 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum nonprime and every diagonal and antidiagonal sum prime.
 * @author Gregory Morse
 */
public class A251845 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A251845() {
    super(4, 0b1101010011, 0b1101010011, 0b10101100, 0b10101100);
  }
}
