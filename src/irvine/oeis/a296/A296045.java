package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A296045 a(n) = [x^n] Product_{k&gt;=1} ((1 + x^(2*k-1))/(1 - x^(2*k)))^n.
 * @author Gregory Morse
 */
public class A296045 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A296045() {
    super((n, j, r) -> Z.valueOf((j & 1) != 0 && (r & 1) == 0 ? -n : n));
  }
}
