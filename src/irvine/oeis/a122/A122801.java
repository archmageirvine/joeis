package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122801 Number of labeled bipartite graphs on 2n vertices having equal parts and no isolated vertices.
 * @author Gregory Morse
 */
public class A122801 extends LambdaSequence {

  /** Construct the sequence. */
  public A122801() {
    super(0, n -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(1), Z.valueOf(n)))
        .multiply(Rationals.SINGLETON.sum(0, n, k -> new Q(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)).multiply(Z.NEG_ONE.pow(k))).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(n)
        .subtract(k).longValueExact()).subtract(1).pow(n))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
