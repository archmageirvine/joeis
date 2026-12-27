package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A359648 Triangle read by rows. T(n, k) = (n!)^2 / (k! * (n - k)! * (floor(n/2)!)^2 * (floor(n/2) + 1)).
 * @author Gregory Morse
 */
public class A359648 extends LambdaTriangle {

  /** Construct the sequence. */
  public A359648() {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(Functions.CATALAN.z(n / 2)).multiply((n & 1) == 0 ? 1 : n));
  }
}
