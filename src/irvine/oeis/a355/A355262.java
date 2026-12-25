package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A355262 Array of Fuss-Catalan numbers read by ascending antidiagonals, A(n, k) = binomial(k*n + 1, k)/(k*n + 1).
 * @author Gregory Morse
 */
public class A355262 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A355262() {
    super(0, 0, 0, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(k).multiply(n).add(1), Z.valueOf(k)), Z.valueOf(k).multiply(n).add(1)).toZ());
  }
}
