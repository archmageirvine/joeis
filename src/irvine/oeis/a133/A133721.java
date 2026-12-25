package irvine.oeis.a133;

import irvine.oeis.gf.MinimalCoverCounts;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A133721 Triangle read by rows: T(m,n) = number of n-balanced and minimal labeled covers of a finite set of m unlabeled elements (m &gt;= 1, 1 &lt;= n &lt;= m).
 * @author Gregory Morse
 */
public class A133721 extends LambdaTriangle {

  /** Construct the sequence. */
  public A133721() {
    super(1, 1, 1, new MinimalCoverCounts()::count);
  }
}
