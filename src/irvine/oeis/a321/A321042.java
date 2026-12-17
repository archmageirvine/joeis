package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A321042 a(n) = [x^n] Product_{k&gt;=1} (1 + x^k)^sigma_n(k).
 * @author Gregory Morse
 */
public class A321042 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A321042() {
    super((n, j, r) -> (r & 1) == 0 ? Jaguar.factor(j).sigma(n).negate() : Jaguar.factor(j).sigma(n));
  }
}
