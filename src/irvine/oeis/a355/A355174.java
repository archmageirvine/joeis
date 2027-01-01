package irvine.oeis.a355;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A355174 The Fuss-Catalan triangle of order 3, read by rows. Related to quartic trees.
 * @author Gregory Morse
 */
public class A355174 extends LambdaTriangle {

  /** Construct the sequence. */
  public A355174() {
    super(0, (n, k) -> k == 0 ? Z.ZERO.pow(n) : Binomial.binomial(3L * n + k - 1, k - 1).multiply(3L * (n - k) + 4).divide(3L * n + 1));
  }
}
