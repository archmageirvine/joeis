package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A111492 Triangle read by rows: a(n,k) = (k-1)! * C(n,k).
 * @author Gregory Morse
 */
public class A111492 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A111492() {
    super(1, 1, 1, (n, k) -> Functions.FACTORIAL.z(k - 1).multiply(Binomial.binomial(n, k)));
  }
}
