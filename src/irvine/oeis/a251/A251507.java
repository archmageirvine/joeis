package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;

/**
 * A251507 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock summing to 3 4 5 6 7 8 or 9.
 * @author Gregory Morse
 */
public class A251507 extends BlockSumArray {

  /** Construct the sequence. */
  public A251507() {
    super(1, 2, 2, 4, 1, 3, 4, 5, 6, 7, 8, 9);
  }
}
