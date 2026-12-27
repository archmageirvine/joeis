package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A190295 A055134(n,k)*k.
 * @author Gregory Morse
 */
public class A190295 extends LambdaTriangle {

  /** Construct the sequence. */
  public A190295() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(n, k).multiply(Z.valueOf(n - 1).pow(n - k)).multiply(k));
  }
}
