package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A347277 Table T(n,k) read by downward antidiagonals: A quotient belonging to a generalization of Euler's theorem.
 * @author Gregory Morse
 */
public class A347277 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A347277() {
    super(1, 1, 1, -1, (n, k) -> new Q(Z.valueOf(k).pow(n)).subtract(new Q(Z.valueOf(k)).pow(Z.valueOf(n).subtract(Functions.PHI.z(n)).longValueExact())).divide(n).toZ());
  }
}
