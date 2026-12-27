package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A370265 Rectangular array, read by antidiagonals: T(n,k) = greatest m such that 2^m divides prime(n+k+1)-prime(n+1).
 * @author Gregory Morse
 */
public class A370265 extends LambdaTriangle {

  /** Construct the sequence. */
  public A370265() {
    super(1, 1, 1, (n, k) -> Z.valueOf(Functions.PRIME.z(n + 2).subtract(Functions.PRIME.z(k + 1)).getLowestSetBit()));
  }
}
