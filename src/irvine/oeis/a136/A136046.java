package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A136046 Bisection of A138543.
 * @author Gregory Morse
 */
public class A136046 extends LambdaSequence {

  /** Construct the sequence. */
  public A136046() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Z.TWO.multiply(n).add(1).longValueExact(), k -> Z.NEG_ONE.pow(k)
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k)))
        .multiply(Functions.CATALAN.z(new Q(Z.valueOf(k).add(1), 2).floor()))
        .multiply(Functions.CATALAN.z(new Q(k, 2).floor())).multiply(new Q(k, 2).floor().multiply(2)
        .add(1)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k), new Q(Z.TWO.multiply(n)
        .subtract(k), 2).floor()))));
  }
}
