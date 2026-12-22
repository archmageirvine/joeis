package irvine.oeis.a186;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A186410 Number of "ON" cells at n-th stage of three-dimensional version of the cellular automaton A183060 using cubes.
 * @author Gregory Morse
 */
public class A186410 extends LambdaSequence {

  /** Construct the sequence. */
  public A186410() {
    super(0, n -> {
      final Q value = new Q(Z.valueOf(n)).add(new Q(4, 5).multiply(Rationals.SINGLETON.sum(1, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> new Q(Z.valueOf(5))
        .pow(Z.valueOf(i).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
