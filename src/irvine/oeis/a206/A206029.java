package irvine.oeis.a206;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206029 a(n) = sum of numbers k &lt;= sigma(n) such that k is not equal to sigma(d) for any divisor d of n where sigma = A000203.
 * @author Gregory Morse
 */
public class A206029 extends LambdaSequence {

  /** Construct the sequence. */
  public A206029() {
    super(1, n -> {
      final Set<Z> seen = new HashSet<>();
      Z res = Functions.TRIANGULAR.z(Functions.SIGMA1.z(n));
      for (final Z d : Jaguar.factor(n).divisors()) {
        final Z s = Functions.SIGMA1.z(d);
        if (seen.add(s)) {
          res = res.subtract(s);
        }
      }
      return res;
    });
  }
}
