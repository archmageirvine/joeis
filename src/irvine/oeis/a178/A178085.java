package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178085 Triangle t(n,m) = 1 - phi(n) + phi(m) + phi(n - m) read by rows, 0&lt;=m&lt;=n.
 * @author Gregory Morse
 */
public class A178085 extends LambdaTriangle {
  /** Construct the sequence. */
  public A178085() {
    super(0, (n, k) -> Functions.PHI.z(k).add(Functions.PHI.z(n - k)).subtract(Functions.PHI.z(n)).add(1));
  }
}
