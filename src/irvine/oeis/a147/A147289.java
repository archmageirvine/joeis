package irvine.oeis.a147;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A147289 A multi-shifted and scaled Pascal triangle: t(n,m)=Binomial[n, m] + Sum[If[n &gt;= 2*k,2*Binomial[n - 2*k, m - k], 0], {k, 1, Floor[n/2]}].
 * @author Gregory Morse
 */
public class A147289 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A147289() {
    super(0, 0, 0, (n, m) -> Binomial.binomial(n, m).add(Integers.SINGLETON.sum(1, n / 2, j -> Binomial.binomial(n - 2 * j, m - j).multiply2())));
  }
}
