package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A303555 Triangle read by rows: T(n,k) = 2^(n-k)*prime(k)#, 1 &lt;= k &lt;= n, where prime(k)# is the product of first k primes.
 * @author Gregory Morse
 */
public class A303555 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A303555() {
    super(1, 1, 1, (n, k) -> Functions.PRIMORIAL_COUNT.z(k).shiftLeft(n - k));
  }
}
