package irvine.oeis.a179;

import irvine.oeis.BlockSumProfileArray;

/**
 * A179618 T(n,k) = Half the number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock diagonal sum differing from its antidiagonal sum by more than 2.
 * @author Gregory Morse
 */
public class A179618 extends BlockSumProfileArray {

  /** Construct the sequence. */
  public A179618() {
    super(2, 0, 1);
  }
}
