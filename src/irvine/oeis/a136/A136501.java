package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A136501 Triangle, read by rows, where T(n,k) = C(2^k,n-k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A136501 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A136501() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.ONE.shiftLeft(k), Z.valueOf(n).subtract(k)));
  }
}
