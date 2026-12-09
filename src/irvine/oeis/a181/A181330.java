package irvine.oeis.a181;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A181330 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k 0's in the top row A 2-composition of n is a nonnegative matrix with two rows, such that each column has at least one nonzero entry and whose entries sum up to n.
 * @author Gregory Morse
 */
public class A181330 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181330() {
    super(new long[] {1, -2, 0, 1}, new long[] {1, -3, -1, 1, 1});
  }
}
