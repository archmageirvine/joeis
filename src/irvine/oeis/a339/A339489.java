package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A339489 T(n, k) = Product(divisors(k) union {k*j : j = 2..floor(n/k)}). Triangle read by rows.
 * @author Gregory Morse
 */
public class A339489 extends LambdaTriangle {

  /** Construct the sequence. */
  public A339489() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).pow(Functions.SIGMA0.l(k)).sqrt().multiply(Z.valueOf(k).pow(n / k - 1)).multiply(Functions.FACTORIAL.z(n / k)));
  }
}
