package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193955
 * @author Gregory Morse
 */
public class A193955 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193955() {
    super((n, k) -> Functions.FIBONACCI.z(n - k + 1), (n, k) -> Z.valueOf(n - k + 1).square());
  }
}
