package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A376878 Triangle read by rows: T(n, k) = n^k * n! * [x^k][y^n]((sec(y) + tan(y)) * exp(x*y)).
 * @author Gregory Morse
 */
public class A376878 extends LambdaTriangle {

  private static final DirectSequence ZIGZAG = DirectSequence.create(0, new A000111());

  /** Construct the sequence. */
  public A376878() {
    super(0, (n, k) -> Z.valueOf(n).pow(k).multiply(Functions.BINOMIAL.z(n, k)).multiply(ZIGZAG.a(n - k)));
  }
}
