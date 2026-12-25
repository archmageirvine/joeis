package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143083 A triangle of coefficients: T(n,m) = (2*n + 2*m + 3)! / (2*(2*m + 1)!*(2*n + 1)!).
 * @author Gregory Morse
 */
public class A143083 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143083() {
    super(1, 0, 0, (n, m) -> Z.valueOf(n).add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(m).add(1).multiply(2).add(1), Z.TWO.multiply(m).add(1))));
  }
}
