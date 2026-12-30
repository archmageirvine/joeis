package irvine.oeis.a184;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A184395 a(n) = number of distinct values obtained when sigma is applied to the divisors of n.
 * @author Gregory Morse
 */
public class A184395 extends LambdaSequence {

  /** Construct the sequence. */
  public A184395() {
    super(1, n -> {
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(Functions.SIGMA1.z(d));
      }
      return Z.valueOf(values.size());
    });
  }
}
