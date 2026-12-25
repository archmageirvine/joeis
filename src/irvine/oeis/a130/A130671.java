package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A130671 Triangular sequence based on Pascal's triangle: t(n,m) = 2*binomial(m, n) - (1 + n*(m - n)).
 * @author Gregory Morse
 */
public class A130671 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A130671() {
    super(1, 0, 0, (m, n) -> Functions.BINOMIAL.z(Z.valueOf(m), Z.valueOf(n)).multiply(2).subtract(Z.valueOf(m).subtract(n).multiply(n).add(1)));
  }
}
