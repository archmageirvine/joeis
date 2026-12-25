package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A210586 Triangle T(n,k) read by rows: T(n,k) is the number of rooted hypertrees on n labeled vertices with k hyperedges, n &gt;= 2, k &gt;= 1.
 * @author Gregory Morse
 */
public class A210586 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A210586() {
    super(2, 2, 1, (n, k) -> Z.valueOf(n).pow(k).multiply(Functions.STIRLING2.z(n - 1, k)));
  }
}
