package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A182878 Triangle read by rows: T(n,k) is the number of lattice paths L_n of weight n having length k (0 &lt;= k &lt;= n). These are paths that start at (0,0) and end on the horizontal axis and whose steps are of the following four kinds: a (1,0)-step with weight 1, a (1,0)-step with weight 2, a (1,1)-step with weight 2, and a (1,-1)-step with weight 1.
 * @author Gregory Morse
 */
public class A182878 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A182878() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(n).subtract(k)).square());
  }
}
