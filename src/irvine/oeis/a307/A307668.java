package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A307668 A(n,k) = Sum_{j=0..floor(n/k)} (-1)^j*binomial(2*n,k*j+n), square array A(n,k) read by antidiagonals, for n &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A307668 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A307668() {
    super(0, 0, 1, -1, (n, k) -> Integers.SINGLETON.sum(0, new Q(n, k).floor().longValueExact(), j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k).multiply(j).add(n)))));
  }
}
