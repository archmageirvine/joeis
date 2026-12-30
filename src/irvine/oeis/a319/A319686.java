package irvine.oeis.a319;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319686 Number of distinct values obtained when arithmetic derivative (A003415) is applied to the divisors of n.
 * @author Gregory Morse
 */
public class A319686 extends LambdaSequence {

  /** Construct the sequence. */
  public A319686() {
    super(1, n -> {
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(Functions.ARD.z(d));
      }
      return Z.valueOf(values.size());
    });
  }
}
