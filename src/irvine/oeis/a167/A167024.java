package irvine.oeis.a167;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A167024 Triangle read by rows: T(n, m) = binomial(n, m)* Sum_{k=0..m} binomial(n, k) for 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A167024 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A167024() {
    super(0, 0, 0, (n, m) -> Binomial.binomial(n, m).multiply(Integers.SINGLETON.sum(0, m, k -> Binomial.binomial(n, k))));
  }
}
