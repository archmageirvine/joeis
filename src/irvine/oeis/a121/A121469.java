package irvine.oeis.a121;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A121469 Triangle read by rows: T(n,k) is the number of directed column-convex polyominoes of area n having k 1-cell columns (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A121469 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A121469() {
    super(new long[] {1, -2}, new long[] {1, -2, -1, -1, 2, 0, 1, -1});
  }
}
