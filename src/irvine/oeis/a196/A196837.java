package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A196837 Coefficient table of numerator polynomials of o.g.f.s for partial sums of powers of positive integers.
 * @author Gregory Morse
 */
public class A196837 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A196837() {
    super(1, 1, 0, (n, m) -> Z.valueOf(n).subtract(m).multiply(Functions.STIRLING1.z(Z.valueOf(n).add(1), Z.valueOf(n).add(1).subtract(m))));
  }
}
