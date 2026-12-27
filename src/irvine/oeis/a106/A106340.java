package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A106340 Triangle T, read by rows, equal to the matrix inverse of the triangle defined by [T^-1](n,k) = (n-k)!*A008278(n+1,k+1), for n&gt;=k&gt;=0, where A008278 is a triangle of Stirling numbers of 2nd kind.
 * @author Gregory Morse
 */
public class A106340 extends Inverse {

  /** Construct the sequence. */
  public A106340() {
    super(0, new LambdaTriangle(0, (n, k) -> Functions.FACTORIAL.z(n - k).multiply(Functions.STIRLING2.z(n + 1, n - k + 1))) { });
  }
}
