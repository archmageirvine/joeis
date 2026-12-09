package irvine.oeis.a251;

import irvine.oeis.MonotonePrimeSumArray;

/**
 * A251481 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock summing to a prime and those sums nondecreasing in every row and column.
 * nondecreasing in every row and column.
 * @author Gregory Morse
 */
public class A251481 extends MonotonePrimeSumArray {

  /** Construct the sequence. */
  public A251481() {
    super(4);
  }
}
