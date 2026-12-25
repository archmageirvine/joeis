package irvine.oeis.a110;

import irvine.oeis.triangle.DelannoyPathStatisticTriangle;

/**
 * A110183 Triangle read by rows: T(n,k) (0&lt;=k&lt;=n) is the number of Delannoy paths of length n, having k (1,1)-steps on the lines y=x, y=x+1 and y=x-1.
 * @author Gregory Morse
 */
public class A110183 extends DelannoyPathStatisticTriangle {

  /** Construct the sequence. */
  public A110183() {
    super(Statistic.NEAR_DIAGONAL, n -> n + 1);
  }
}
