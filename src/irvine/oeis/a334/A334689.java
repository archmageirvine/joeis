package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A334689 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) =  k!*(Stirling2(n,k)+(k+1)*Stirling2(n,k+1))^2.
 * @author Gregory Morse
 */
public class A334689 extends LambdaTriangle {

  /** Construct the sequence. */
  public A334689() {
    super(0, (n, k) -> Functions.FACTORIAL.z(k).multiply(Functions.STIRLING2.z(n, k).add(Functions.STIRLING2.z(n, k + 1).multiply(k + 1)).square()));
  }
}
