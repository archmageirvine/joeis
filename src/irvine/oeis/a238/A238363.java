package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A238363 Coefficients for the commutator for the logarithm of the derivative operator [log(D),x^n D^n]=d[(xD)!/(xD-n)!]/d(xD) expanded in the operators :xD:^k.
 * @author Gregory Morse
 */
public class A238363 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A238363() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k).subtract(1)).multiply(Functions.FACTORIAL.z(n)),
        Z.valueOf(n).subtract(k).multiply(Functions.FACTORIAL.z(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
