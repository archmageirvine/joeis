package irvine.oeis.a359;

import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A359563 Odd numbers that have at least two divisors with the same value of the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A359563 extends FilterSequence {

  /** Construct the sequence. */
  public A359563() {
    super(1, new A005408(), n -> {
      final HashMap<Z, Integer> counts = new HashMap<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (counts.merge(Functions.PHI.z(d), 1, Integer::sum) == 2) {
          return true;
        }
      }
      return false;
    });
  }
}
