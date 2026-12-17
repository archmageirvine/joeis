package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A298986 a(n) = [x^n] Product_{k&gt;=1} (1 - n*x^k)^k.
 * @author Gregory Morse
 */
public class A298986 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A298986() {
    super((n, j, r) -> Z.valueOf(n).pow(r).multiply(j).negate());
  }
}
