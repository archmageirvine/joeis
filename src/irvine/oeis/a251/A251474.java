package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;

/**
 * A251474 T(n,k) = Number of (n+1) X (k+1) 0..5 arrays with every 2 X 2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251474 extends BlockSumArray {

  /** Construct the sequence. */
  public A251474() {
    super(1, 2, 2, 6, 1, 2, 3, 5, 7, 11, 13, 17, 19);
  }
}
