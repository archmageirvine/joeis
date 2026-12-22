package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A293042 Number of even permutations p of {1,...,n} such that p(i) is not i or i+1.
 * @author Gregory Morse
 */
public class A293042 extends LambdaSequence {

  /** Construct the sequence. */
  public A293042() {
    super(0, n -> {
      final Q value = new Q(Integers.SINGLETON.sum(0, n, k -> Z.valueOf(-1).pow(Z.valueOf(n).subtract(k))
        .multiply(Functions.FACTORIAL.z(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k),
        Z.valueOf(2).multiply(k)))).add(Z.valueOf(-1).pow(Z.valueOf(n).subtract(1))
        .multiply(new Q(Z.valueOf(n).subtract(1), 2).floor())), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
