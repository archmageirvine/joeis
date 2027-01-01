package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A398136 Triangle read by rows: T(n, k) = n! * n^(n - k) / (n - k)!.
 * @author Gregory Morse
 */
public class A398136 extends LambdaTriangle {

  /** Construct the sequence. */
  public A398136() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(n - k)).multiply(Z.valueOf(n).pow(n - k)));
  }
}
