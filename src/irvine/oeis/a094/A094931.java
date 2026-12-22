package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A094931 A measure of the excess of the mean of the set of 4 consecutive primes over the 2nd of the set.
 * @author Gregory Morse
 */
public class A094931 extends LambdaSequence {

  /** Construct the sequence. */
  public A094931() {
    super(4, n -> {
      final Q value = (new Q(Functions.PRIME.z(Z.valueOf(n).subtract(3)).add(Functions.PRIME.z(Z.valueOf(n).subtract(2)))
        .add(Functions.PRIME.z(Z.valueOf(n).subtract(1))).add(Functions.PRIME.z(n)), 4)
        .subtract(Functions.PRIME.z(Z.valueOf(n).subtract(2)))
        .compareTo(new Q(Z.valueOf(0))) > 0) ? new Q(Z.valueOf(4))
        .multiply(new Q(Functions.PRIME.z(Z.valueOf(n).subtract(3)).add(Functions.PRIME.z(Z.valueOf(n)
        .subtract(2))).add(Functions.PRIME.z(Z.valueOf(n).subtract(1))).add(Functions.PRIME.z(n)), 4)
        .subtract(Functions.PRIME.z(Z.valueOf(n).subtract(2)))) : new Q(Z.valueOf(0));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
