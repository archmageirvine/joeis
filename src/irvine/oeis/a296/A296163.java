package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A296163 a(n) = [x^n] Product_{k&gt;=1} ((1 - x^(5*k))/(1 - x^k))^n.
 * @author Gregory Morse
 */
public class A296163 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A296163() {
    super((n, j, r) -> j % 5 == 0 ? Z.ZERO : Z.valueOf(n));
  }
}
