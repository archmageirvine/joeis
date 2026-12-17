package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A300457 a(n) = [x^n] Product_{k=1..n} (1 - x^k)^(n^k).
 * @author Gregory Morse
 */
public class A300457 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A300457() {
    super((n, j, r) -> Z.valueOf(n).pow(j).negate());
  }
}
