package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A352940 The largest positive integer k such that binomial(k+1,2) &lt;= binomial(n,2)^2.
 * @author Gregory Morse
 */
public class A352940 extends LambdaSequence {

  /** Construct the sequence. */
  public A352940() {
    super(3, n ->
      new Q(Functions.SQRT.z(Z.valueOf(n).square().multiply(Z.TWO.multiply(n).subtract(4).multiply(n)
        .add(2)).add(1)).subtract(1), 2).floor());
  }
}
