package irvine.oeis.a291;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A291697 a(n) = [x^n] Product_{k&gt;=0} ((1 + x^(2*k+1))/(1 - x^(2*k+1)))^n.
 * @author Gregory Morse
 */
public class A291697 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A291697() {
    super((n, j, r) -> (j & r & 1) == 0 ? Z.ZERO : Z.valueOf(2L * n));
  }
}
