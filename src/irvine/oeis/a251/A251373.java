package irvine.oeis.a251;

import irvine.oeis.BlockSumProfileArray;

/**
 * A251373 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock summing to 1 2 3 4 5 6 or 7.
 * @author Gregory Morse
 */
public class A251373 extends BlockSumProfileArray {

  /** Construct the sequence. */
  public A251373() {
    super(3, 1, 2, 3, 4, 5, 6, 7);
  }
}
