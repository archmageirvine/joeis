package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A339496 T(n, k) = Sum(divisors(k) union {k*j : j = 2..floor(n/k)}). Triangle read by rows.
 * @author Gregory Morse
 */
public class A339496 extends LambdaTriangle {

  /** Construct the sequence. */
  public A339496() {
    super(1, 1, 1, (n, k) -> Functions.SIGMA1.z(k).add(Functions.TRIANGULAR.z(n / k).subtract(1).multiply(k)));
  }
}
