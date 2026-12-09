package irvine.oeis.a181;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A181336 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k even entries in the top row. A 2-composition of n is a nonnegative matrix with two rows, such that each column has at least one nonzero entry and whose entries sum up to n.
 * @author Gregory Morse
 */
public class A181336 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181336() {
    super(new long[] {1, -1, 0, -1, 0, 0, 1}, new long[] {1, -2, -1, -1, -1, 0, 1, 1});
  }
}
