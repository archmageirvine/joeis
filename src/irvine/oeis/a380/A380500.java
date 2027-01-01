package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A380500 Table T(n,k) = phi(phi(prime(n)^k)), n &gt;= 1, k &gt;= 0, read by upwards antidiagonals, where phi = A000010.
 * @author Gregory Morse
 */
public class A380500 extends LambdaArray {

  /** Construct the sequence. */
  public A380500() {
    super(1, 0, 0, 1, (n, k) -> Functions.PHI.z(Functions.PHI.z(Functions.PRIME.z(n + 1).pow(k))));
  }
}
