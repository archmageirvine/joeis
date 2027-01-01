package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A130540 Triangle read by rows T(n,k) in which column k lists the terms of A000203 interspersed with (k-1) zeros, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A130540 extends LambdaTriangle {

  /** Construct the sequence. */
  public A130540() {
    super(1, 1, 1, (n, k) -> n % k == 0 ? Functions.SIGMA1.z(n / k) : Z.ZERO);
  }
}
