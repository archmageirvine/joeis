package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A356857 Triangle of numbers T(n,k) = (-1)^(n-k)*(n+1)!*Stirling2(n,k)/(k+1).
 * @author Gregory Morse
 */
public class A356857 extends LambdaTriangle {

  /** Construct the sequence. */
  public A356857() {
    super(1, 1, 1, (n, k) -> Functions.FACTORIAL.z(n + 1).multiply(Functions.STIRLING2.z(n, k)).divide(k + 1).multiply(((n - k) & 1) == 0 ? 1 : -1));
  }
}
