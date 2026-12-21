package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A177806 Triangle read by rows: T(n,k) = prime(k)^(n-1) mod prime(n), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A177806 extends LambdaTriangle {

  /** Construct the sequence. */
  public A177806() {
    super(1, 1, 1, (n, k) -> Functions.PRIME.z(k).modPow(n - 1, Functions.PRIME.z(n)));
  }
}
