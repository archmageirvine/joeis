package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;

/**
 * A251390 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock summing to 2 3 4 5 or 6.
 * @author Gregory Morse
 */
public class A251390 extends BlockSumArray {

  /** Construct the sequence. */
  public A251390() {
    super(1, 2, 2, 3, 1, 2, 3, 4, 5, 6);
  }
}
