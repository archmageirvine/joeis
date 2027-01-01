package irvine.oeis.a348;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348158 a(n) is the sum of the distinct values obtained when the Euler totient function is applied to the divisors of n.
 * @author Gregory Morse
 */
public class A348158 extends LambdaSequence {

  /** Construct the sequence. */
  public A348158() {
    super(1, n -> {
      final HashSet<Z> seen = new HashSet<>();
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final Z phi = Functions.PHI.z(d);
        if (seen.add(phi)) {
          sum = sum.add(phi);
        }
      }
      return sum;
    });
  }
}
