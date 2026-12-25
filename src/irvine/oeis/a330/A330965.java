package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A330965 Array read by descending antidiagonals: A(n,k) = (1 + k*n)*C(n) where C(n) = Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A330965 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A330965() {
    super(0, 0, 0, -1, (n, k) -> new Q(Z.valueOf(k).multiply(n).add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(n))), Z.valueOf(n).add(1)).toZ());
  }
}
