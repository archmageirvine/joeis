package irvine.oeis.a373;

import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373531 a(n) is the maximum number of divisors of n with an equal value of the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A373531 extends LambdaSequence {

  /** Construct the sequence. */
  public A373531() {
    super(1, n -> {
      final HashMap<Z, Integer> counts = new HashMap<>();
      int max = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        max = Math.max(max, counts.merge(Functions.PHI.z(d), 1, Integer::sum));
      }
      return Z.valueOf(max);
    });
  }
}
