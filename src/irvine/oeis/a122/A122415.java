package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A122415 Triangle T(n,k) for 1 &lt; k &lt; n read by rows, where T(n,k) = 1 if gcd(n,k) is prime, 0 otherwise.
 * @author Gregory Morse
 */
public class A122415 extends LambdaTriangle {

  /** Construct the sequence. */
  public A122415() {
    super(3, 3, 2, (n, k) -> Functions.GCD.z(n, k).isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
