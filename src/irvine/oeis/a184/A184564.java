package irvine.oeis.a184;

import irvine.oeis.BlockSumArray;

/**
 * A184564 T(n,k) = number of (n+1)X(k+1) 0..2 arrays with no 2X2 subblock summing to less than 4.
 * @author Gregory Morse
 */
public class A184564 extends BlockSumArray {

  /** Construct the sequence. */
  public A184564() {
    super(1, 2, 2, 3, 1, 4, 5, 6, 7, 8);
  }
}
