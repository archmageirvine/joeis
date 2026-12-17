package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A319647 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - x^k)^sigma_n(k).
 * @author Gregory Morse
 */
public class A319647 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A319647() {
    super((n, j, r) -> Jaguar.factor(j).sigma(n));
  }
}
