package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A296164 a(n) = [x^n] Product_{k&gt;=1} ((1 + x^k)/(1 + x^(3*k)))^n.
 * @author Gregory Morse
 */
public class A296164 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A296164() {
    super((n, j, r) -> j % 3 == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? -n : n));
  }
}
