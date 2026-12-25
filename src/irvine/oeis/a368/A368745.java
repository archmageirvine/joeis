package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A368745 Triangular array read by rows: T(n, k) is the number of n X 2 Young tableaux with k vertical walls.
 * @author Gregory Morse
 */
public class A368745 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A368745() {
    super(0, 0, 0, (n, k) -> new Q(1, Z.valueOf(n).add(1).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(n))).toZ());
  }
}
