package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A298988 a(n) = [x^n] Product_{k&gt;=1} 1/(1 + n*x^k)^k.
 * @author Gregory Morse
 */
public class A298988 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A298988() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n).pow(r).multiply(j) : Z.valueOf(n).pow(r).multiply(j).negate());
  }
}
