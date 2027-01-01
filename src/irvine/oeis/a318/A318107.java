package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A318107 Triangle read by rows: T(n,k) = (3*n - 2*k)!/((n-k)!^3*k!).
 * @author Gregory Morse
 */
public class A318107 extends LambdaTriangle {

  /** Construct the sequence. */
  public A318107() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(3L * n - 2L * k)
      .divide(Functions.FACTORIAL.z(n - k).pow(3)).divide(Functions.FACTORIAL.z(k)));
  }
}
