package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A243594 Triangle read by rows: T(n,k) = coefficient of [x^(n-k)] in the expansion of the polynomial (x+n)^n.
 * @author Gregory Morse
 */
public class A243594 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A243594() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(n).pow(k)));
  }
}
