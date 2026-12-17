package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A344095 a(n) = [x^n] Product_{k&gt;=1} 1 / (1 - n^(k+1)*x^k).
 * @author Gregory Morse
 */
public class A344095 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A344095() {
    super((n, j, r) -> Z.valueOf(n).pow((j + 1) * r));
  }
}
