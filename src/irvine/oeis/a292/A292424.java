package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A292424 a(n) = [x^n] Product_{k=1..n} 1/((1 - x)^k * (1 - x^k)).
 * @author Gregory Morse
 */
public class A292424 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A292424() {
    super((n, j, r) -> j == 1 ? Z.valueOf(n).multiply(n + 1L).divide2().add(1) : Z.ONE);
  }
}
