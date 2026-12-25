package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A357255 Triangular array: row n gives the recurrence coefficients for the sequence (c(k) = number of subsets of {1,2,...,n} that have at least k-1 elements) for k &gt;= 1.
 * @author Gregory Morse
 */
public class A357255 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A357255() {
    super(1, 1, 1, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.NEG_ONE.pow(Z.valueOf(k).subtract(1))).multiply(Z.valueOf(n).add(k)), n).toZ());
  }
}
