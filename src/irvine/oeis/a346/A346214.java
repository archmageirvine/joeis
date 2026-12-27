package irvine.oeis.a346;

import irvine.math.group.NilpotentMatrixCounts;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A346214 Triangular array read by rows.  T(n,k) is the number of nilpotent n X n matrices over GF(2) with index k, 1 &lt;= k &lt;= n, n &gt;= 1.
 * @author Gregory Morse
 */
public class A346214 extends LambdaTriangle {

  /** Construct the sequence. */
  public A346214() {
    super(1, 1, 1, new NilpotentMatrixCounts(2)::index);
  }
}
