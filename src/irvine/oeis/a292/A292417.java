package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A292417 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - n^2*x^k).
 * @author Gregory Morse
 */
public class A292417 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A292417() {
    super((n, j, r) -> Z.valueOf(n).pow(2 * r));
  }
}
