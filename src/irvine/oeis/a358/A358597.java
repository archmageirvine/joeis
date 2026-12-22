package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358597 Number of n-tuples (p_1, p_2, ..., p_n) of Dyck paths of semilength n+1, such that each p_i is never below p_{i-1}.
 * @author Gregory Morse
 */
public class A358597 extends LambdaSequence {

  /** Construct the sequence. */
  public A358597() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.product(1, n, i -> Rationals.SINGLETON.product(i, n, j -> new Q(Z.valueOf(i)
        .add(j).add(Z.valueOf(2).multiply(n)), Z.valueOf(i).add(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
