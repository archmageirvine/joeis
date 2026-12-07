package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A255616 Table read by antidiagonals, T(n,k) = floor(sqrt(k^n)), n &gt;= 0, k &gt;=1.
 * @author Gregory Morse
 */
public class A255616 extends LambdaArray {

  /** Construct the sequence. */
  public A255616() {
    super(0, (n, k) -> Z.valueOf(k + 1L).pow(n).sqrt());
  }
}
