package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A298985 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - n*x^k)^k.
 * @author Gregory Morse
 */
public class A298985 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A298985() {
    super((n, j, r) -> Z.valueOf(n).pow(r).multiply(j));
  }
}
