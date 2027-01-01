package irvine.oeis.a359;

import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A359565 Numbers that have at least three divisors with the same value of the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A359565 extends FilterSequence {

  /** Construct the sequence. */
  public A359565() {
    super(1, new A000027(), n -> {
      final HashMap<Z, Integer> counts = new HashMap<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (counts.merge(Functions.PHI.z(d), 1, Integer::sum) == 3) {
          return true;
        }
      }
      return false;
    });
  }
}
