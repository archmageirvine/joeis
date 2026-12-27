package irvine.oeis.a346;

import irvine.math.group.NilpotentMatrixCounts;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A346412 Triangular array read by rows: T(n,k) is the number of nilpotent n X n matrices over GF(2) having rank k, 0 &lt;= k &lt;= n-1, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346412 extends LambdaTriangle {

  /** Construct the sequence. */
  public A346412() {
    super(1, 1, 0, new NilpotentMatrixCounts(2)::rank);
  }
}
