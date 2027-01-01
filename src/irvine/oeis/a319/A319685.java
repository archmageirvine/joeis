package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003415;
import java.util.HashSet;

/**
 * A319685 Number of distinct values obtained when arithmetic derivative (A003415) is applied to proper divisors of n.
 * @author Gregory Morse
 */
public class A319685 extends LambdaSequence {

  /** Construct the sequence. */
  public A319685() {
    super(1, n -> {
      final A003415 derivative = new A003415();
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.equals(Z.valueOf(n))) {
          values.add(derivative.a(d));
        }
      }
      return Z.valueOf(values.size());
    });
  }
}
