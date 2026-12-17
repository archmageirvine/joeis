package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A321261 a(n) = [x^n] Product_{k&gt;=1} (1 + x^k)^(sigma_n(k)-k^n).
 * @author Gregory Morse
 */
public class A321261 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A321261() {
    super((n, j, r) -> (r & 1) == 0 ? Jaguar.factor(j).sigma(n).subtract(Z.valueOf(j).pow(n)).negate() : Jaguar.factor(j).sigma(n).subtract(Z.valueOf(j).pow(n)));
  }
}
