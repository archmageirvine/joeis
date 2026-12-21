package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;

/**
 * A403034 Numbers k &gt;= 2 such that the convex hull of the points (x,y) with 1 &lt;= x,y &lt;= k-1 and x*y == 1 (mod k) has exactly 2*(tau(k-1) - 1) vertices, where tau = A000005.
 * @author Sean A. Irvine
 */
public class A403034 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A403034() {
    super(1, 2, new A403031(), (n, k) -> Functions.SIGMA0.z(n - 1).subtract(1).multiply2().equals(k));
  }
}
