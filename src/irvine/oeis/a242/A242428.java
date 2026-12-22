package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242428 Length of longest chain of nonempty proper subsemigroups of the dual symmetric inverse monoid.
 * @author Gregory Morse
 */
public class A242428 extends LambdaSequence {

  /** Construct the sequence. */
  public A242428() {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(1, n, i -> new Q(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(i)))
        .multiply(new Q(Functions.FACTORIAL.z(i).multiply(Functions.STIRLING2.z(Z.valueOf(n),
        Z.valueOf(i)).subtract(1)), 2)
        .subtract(Z.valueOf(i).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).add(new Q(Z.valueOf(3).multiply(i), 2).ceiling()).add(1))).subtract(n).subtract(1);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
