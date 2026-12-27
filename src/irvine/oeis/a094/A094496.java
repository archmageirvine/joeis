package irvine.oeis.a094;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A094496 Triangle read by rows: T(n,k) = binomial(n,k) - binomial(n,k) mod n^2, with T(0,0) = 1.
 * @author Gregory Morse
 */
public class A094496 extends LambdaTriangle {

  /** Construct the sequence. */
  public A094496() {
    super(0, (n, k) -> n < 2 ? Z.ONE : Binomial.binomial(n, k).divide((long) n * n).multiply((long) n * n));
  }
}
