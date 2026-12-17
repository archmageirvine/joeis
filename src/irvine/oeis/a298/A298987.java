package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A298987 a(n) = [x^n] Product_{k&gt;=1} (1 + n*x^k)^k.
 * @author Gregory Morse
 */
public class A298987 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A298987() {
    super((n, j, r) -> (r & 1) == 0 ? Z.valueOf(n).pow(r).multiply(j).negate() : Z.valueOf(n).pow(r).multiply(j));
  }
}
