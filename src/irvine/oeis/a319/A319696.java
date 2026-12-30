package irvine.oeis.a319;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319696 Number of distinct values obtained when Euler phi (A000010) is applied to the divisors of n.
 * @author Gregory Morse
 */
public class A319696 extends LambdaSequence {

  /** Construct the sequence. */
  public A319696() {
    super(1, n -> {
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(Functions.PHI.z(d));
      }
      return Z.valueOf(values.size());
    });
  }
}
