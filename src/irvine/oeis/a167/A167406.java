package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A167406 Sequence a(n) gives the number of ways to seat 2n people around a circular table so that person i does not sit across from person n+i for any 1 &lt;= i &lt;= n.
 * @author Gregory Morse
 */
public class A167406 extends LambdaSequence {

  /** Construct the sequence. */
  public A167406() {
    super(1, n -> {
      final Q value = new Q(Functions.FACTORIAL.z(n).pow(2), Z.valueOf(2).multiply(n)).multiply(Rationals.SINGLETON.sum(0,
        Z.valueOf(n).add(1).longValueExact(), k -> new Q(Z.valueOf(-1).pow(k), Functions.FACTORIAL.z(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(Z.valueOf(2).multiply(k)),
        Z.valueOf(n).subtract(k))).multiply(Z.ONE.shiftLeft(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
