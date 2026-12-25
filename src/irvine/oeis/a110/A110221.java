package irvine.oeis.a110;

import irvine.oeis.triangle.DelannoyPathStatisticTriangle;

/**
 * A110221 Triangle read by rows: T(n,k) (0&lt;=k&lt;=floor(n/2)) is the number of Delannoy paths of length n, having k ED's.
 * @author Gregory Morse
 */
public class A110221 extends DelannoyPathStatisticTriangle {

  /** Construct the sequence. */
  public A110221() {
    super(Statistic.EAST_DIAGONAL, n -> n / 2 + 1);
  }
}
