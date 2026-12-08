package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;

/**
 * A251210 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock summing to a nonzero multiple of 2.
 * @author Gregory Morse
 */
public class A251210 extends BlockSumArray {

  /** Construct the sequence. */
  public A251210() {
    super(1, 2, 2, 3, 1, 2, 4, 6, 8);
  }
}
