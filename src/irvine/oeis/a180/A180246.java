package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A180246 Triangle T(n,k) read by rows: T(n,k) = Sum_{j=0..k} (-1)^j *binomial(n+1,j)*(k+2-j)^n, 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A180246 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A180246() {
    super(1, 1, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(n)
        .add(1), Z.valueOf(j))).multiply(Z.valueOf(k).subtract(j).add(2).pow(n))));
  }
}
