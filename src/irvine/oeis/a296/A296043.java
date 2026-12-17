package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A296043 a(n) = [x^n] Product_{k&gt;=1} ((1 + x^(2*k-1))/(1 + x^(2*k)))^n.
 * @author Gregory Morse
 */
public class A296043 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A296043() {
    super((n, j, r) -> Z.valueOf(((j ^ r) & 1) == 0 ? n : -n));
  }
}
