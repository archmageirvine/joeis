package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A168623 Triangle read by rows: T(n, k) = [x^k]( 9*(1+x)^n - 8*(1 + x^n) ), with T(0, 0) = 1.
 * @author Gregory Morse
 */
public class A168623 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A168623() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(9));
  }
}
