package irvine.oeis.a251;

import irvine.oeis.MonotonePrimeSumArray;

/**
 * A251467 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock summing to a prime and those sums nondecreasing in every row and column.
 * nondecreasing in every row and column.
 * @author Gregory Morse
 */
public class A251467 extends MonotonePrimeSumArray {

  /** Construct the sequence. */
  public A251467() {
    super(3);
  }
}
