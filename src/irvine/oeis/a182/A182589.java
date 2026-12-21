package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182589 Number of p-gons in cubic curve, where p = n-th prime.
 * @author Gregory Morse
 */
public class A182589 extends LambdaSequence {

  /** Construct the sequence. */
  public A182589() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      final Q value = new Q(Z.valueOf(8)).multiply(new Q(Z.valueOf(2)).pow(p.subtract(2).longValueExact()).add(1))
        .multiply(new Q(Z.valueOf(2)).pow(p.subtract(1).longValueExact()).subtract(1)).divide(p);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
