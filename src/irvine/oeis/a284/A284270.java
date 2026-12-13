package irvine.oeis.a284;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.triangle.LambdaArray;

/**
 * A284270
 * @author Gregory Morse
 */
public class A284270 extends LambdaArray {

  private static final A065621 MULTIPLIERS = new A065621();

  /** Construct the sequence. */
  public A284270() {
    super(1, 1, 1, -1, (n, k) -> BinaryPolynomial.multiply(MULTIPLIERS.a(n), Z.valueOf(k)).mod(Z.valueOf(n)));
  }
}
