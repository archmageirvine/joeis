package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A321068 a(n) = [x^n] Product_{k&gt;=1} ((1 - x^k)/(1 + x^k))^sigma_n(k).
 * @author Gregory Morse
 */
public class A321068 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A321068() {
    super((n, j, r) -> (r & 1) == 0 ? Z.ZERO : Jaguar.factor(j).sigma(n).multiply(-2));
  }
}
