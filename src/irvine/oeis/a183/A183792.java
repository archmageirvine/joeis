package irvine.oeis.a183;

import irvine.oeis.BlockSumArray;

/**
 * A183792 T(n,k)=Half the number of (n+1)X(k+1) 0..2 arrays with no 2X2 subblock having sum 4.
 * @author Gregory Morse
 */
public class A183792 extends BlockSumArray {

  /** Construct the sequence. */
  public A183792() {
    super(1, 2, 2, 3, 2, 0, 1, 2, 3, 5, 6, 7, 8);
  }
}
