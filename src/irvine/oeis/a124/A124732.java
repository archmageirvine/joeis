package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A124732 Triangle P*M, where P is the Pascal triangle written as an infinite lower triangular matrix and M is the infinite bidiagonal matrix with (1,2,1,2,...) in the main diagonal and (2,1,2,1,...) in the subdiagonal.
 * @author Gregory Morse
 */
public class A124732 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A124732() {
    super(1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(3).multiply(n).subtract(Z.NEG_ONE.pow(k).multiply(Z.valueOf(n).subtract(Z.valueOf(2).multiply(k))))), 2).divide(n).toZ());
  }
}
