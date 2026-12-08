package irvine.oeis.a184;

import irvine.oeis.BlockSumArray;

/**
 * A184673 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock summing to less than 6.
 * @author Gregory Morse
 */
public class A184673 extends BlockSumArray {

  /** Construct the sequence. */
  public A184673() {
    super(1, 2, 2, 4, 1, 6, 7, 8, 9, 10, 11, 12);
  }
}
