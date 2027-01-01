package irvine.oeis.a184;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184396 a(n) = number of numbers k &lt;= sigma(n) such that k is not equal to sigma(d) for any divisor d of n, where sigma = A000203.
 * @author Gregory Morse
 */
public class A184396 extends LambdaSequence {

  /** Construct the sequence. */
  public A184396() {
    super(1, n -> {
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(Functions.SIGMA1.z(d));
      }
      return Functions.SIGMA1.z(n).subtract(values.size());
    });
  }
}
