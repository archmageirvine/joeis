package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A354797 Triangle read by rows. T(n, k) = |Stirling1(n, k)| * Stirling2(n + k, n) = A132393(n, k) * A048993(n + k, n).
 * @author Gregory Morse
 */
public class A354797 extends LambdaTriangle {

  /** Construct the sequence. */
  public A354797() {
    super(0, (n, k) -> Functions.STIRLING1.z(n, k).abs().multiply(Functions.STIRLING2.z(n + k, n)));
  }
}
