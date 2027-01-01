package irvine.oeis.a206;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206031 a(n) = product of numbers k &lt;= sigma(n) such that k = sigma(d) for any divisor d of n where sigma = A000203.
 * @author Gregory Morse
 */
public class A206031 extends LambdaSequence {

  /** Construct the sequence. */
  public A206031() {
    super(1, n -> {
      final Set<Z> seen = new HashSet<>();
      Z res = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final Z s = Functions.SIGMA1.z(d);
        if (seen.add(s)) {
          res = res.multiply(s);
        }
      }
      return res;
    });
  }
}
