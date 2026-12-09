package irvine.oeis.a181;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A181308 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k columns with an odd sum (0&lt;=k&lt;=n). A 2-composition of n is a nonnegative matrix with two rows, such that each column has at least one nonzero entry and whose entries sum up to n.
 * @author Gregory Morse
 */
public class A181308 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181308() {
    super(new long[] {1, 0, 0, -2, 0, 0, 0, 0, 0, 0, 1}, new long[] {1, 0, -2, -5, 0, 0, 0, 0, 0, 0, 2});
  }
}
