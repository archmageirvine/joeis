package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A336224 Numbers k such that the largest square dividing k is a unitary divisor of k and its square root has an even number of prime divisors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A336224 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336224() {
    super(1, k -> {
      final FactorSequence fs = Jaguar.factor(k);
      int count = 0;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        if (e > 1 && (e & 1) != 0) {
          return false;
        }
        count += e / 2;
      }
      return (count & 1) == 0;
    });
  }
}
