package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A336222 Numbers k such that the square root of the largest square dividing k has an even number of prime divisors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A336222 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336222() {
    super(1, k -> {
      final FactorSequence fs = Jaguar.factor(k);
      int count = 0;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        count += e / 2;
      }
      return (count & 1) == 0;
    });
  }
}
