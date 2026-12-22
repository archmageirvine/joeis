package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A167034 Triangle t(n,m)= (m+1)^n*binomial(n,m) if m &lt;= n/2, otherwise t(n,m) = t(n,n-m).
 * @author Gregory Morse
 */
public class A167034 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A167034() {
    super(0, 0, 0, (n, k) ->
      (new Q(n, 2).floor().compareTo(Z.valueOf(k)) >= 0) ? Z.valueOf(k).add(1).pow(n)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))) : Z.valueOf(n).subtract(k).add(1)
        .pow(n).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k))));
  }
}
