package irvine.oeis.a121;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A121481 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n, having k peaks at odd level (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A121481 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A121481() {
    super(new long[] {1, -1, 0, -3, -1, 0, 2, -1, 0, 0, 2, 3, 0, 0, 0, 0, 1, 1}, new long[] {1, -1, -1, -4, 0, 0, 2, 1, 1, 0, 4, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1});
  }
}
