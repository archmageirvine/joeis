package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368367 AGM transform of factorials.
 * @author Gregory Morse
 */
public class A368367 extends LambdaSequence {

  /** Construct the sequence. */
  public A368367() {
    super(1, n -> {
      final Q value = new Q(Integers.SINGLETON.sum(1, n, i -> Functions.FACTORIAL.z(i)).pow(n))
        .subtract(new Q(Z.valueOf(n).pow(n)).multiply(Rationals.SINGLETON.product(2, n,
        i -> new Q(Z.valueOf(i)).pow(Z.valueOf(n).subtract(i).add(1).longValueExact()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
