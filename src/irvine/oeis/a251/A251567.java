package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;

/**
 * A251567 T(n,k)=Number of (n+1)X(k+1) 0..7 arrays with every 2X2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251567 extends BlockSumArray {

  /** Construct the sequence. */
  public A251567() {
    super(1, 2, 2, 8, 1, 2, 3, 5, 7, 11, 13, 17, 19, 23);
  }
}
