package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A336418 Numbers with a factorial number of divisors.
 * @author Gregory Morse
 */
public class A336418 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336418() {
    super(1, k -> {
      final long tau = Functions.SIGMA0.l(k);
      long f = 1;
      for (long j = 2; f < tau; ++j) {
        f *= j;
      }
      return f == tau;
    });
  }
}
