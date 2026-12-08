package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;

/**
 * A251524 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays with every 2 X 2 subblock summing to 2 3 4 5 6 7 8 9 or 10.
 * @author Gregory Morse
 */
public class A251524 extends BlockSumArray {

  /** Construct the sequence. */
  public A251524() {
    super(1, 2, 2, 4, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
  }
}
