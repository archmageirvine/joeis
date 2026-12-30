package irvine.oeis.a336;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A336223 Numbers k such that the largest square dividing k is a unitary divisor of k and its square root has an even number of distinct prime divisors.
 * @author Gregory Morse
 */
public class A336223 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336223() {
    super(1, k -> {
      final FactorSequence fs = Jaguar.factor(k);
      int count = 0;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        if (e > 1 && (e & 1) != 0) {
          return false;
        }
        count += e > 1 ? 1 : 0;
      }
      return (count & 1) == 0;
    });
  }
}
