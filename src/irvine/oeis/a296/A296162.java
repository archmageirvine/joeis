package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A296162 a(n) = [x^n] Product_{k&gt;=1} ((1 - x^(3*k))/(1 - x^k))^n.
 * @author Gregory Morse
 */
public class A296162 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A296162() {
    super((n, j, r) -> j % 3 == 0 ? Z.ZERO : Z.valueOf(n));
  }
}
