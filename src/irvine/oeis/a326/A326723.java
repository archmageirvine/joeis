package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000182;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A326723 Triangle read by rows: T(n, k) = (-1)^(n - k) * binomial(n, k) * A000182(n).
 * @author Gregory Morse
 */
public class A326723 extends LambdaTriangle {

  private static final DirectSequence TANGENT = DirectSequence.create(1, new A000182());

  /** Construct the sequence. */
  public A326723() {
    super(0, (n, k) -> n == 0 ? Z.ZERO : Functions.BINOMIAL.z(n, k).multiply(TANGENT.a(n)).multiply(((n - k) & 1) == 0 ? 1 : -1));
  }
}
