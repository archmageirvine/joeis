package irvine.oeis.a260;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A260598 Numbers n such that the sum of the divisors of n equals the fourth power of the sum of the digits of n.
 * @author Georg Fischer, Gregory Morse
 */
public class A260598 extends FiniteSequence {

  /** Construct the sequence. */
  public A260598() {
    super(1, FINITE, new Z[0]);
    // For d >= 9 digits, (9d)^4 < 10^(d-1) <= sigma(n).
    final TreeSet<Z> values = new TreeSet<>();
    for (int s = 1; s <= 8 * 9; ++s) {
      for (final Z n : InverseSigma.inverseSigma(Z.valueOf(s).pow(4), 1)) {
        if (Functions.DIGIT_SUM.i(n) == s) {
          values.add(n);
        }
      }
    }
    for (final Z n : values) {
      add(n);
    }
  }
}
