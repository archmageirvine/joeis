package irvine.oeis.a324;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A324793 Numbers k such that A000793(k) = A159685(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A324793 extends FiniteSequence {

  /** Construct the sequence. */
  public A324793() {
    super(1, FINITE, new int[0]);
    // Use the finite range stated by the OEIS. Compute Landau's
    // function by selecting at most one power of each prime.
    final Z[] best = new Z[78];
    Arrays.fill(best, Z.ONE);
    final Fast primes = new Fast();
    for (int p = 2; p < best.length; p = (int) primes.nextPrime(p)) {
      for (int k = best.length - 1; k >= p; --k) {
        for (int q = p; q <= k; q *= p) {
          best[k] = best[k].max(best[k - q].multiply(q));
        }
      }
    }
    // Equality with the restricted maximum is equivalent to squarefreeness.
    for (int k = 1; k < best.length; ++k) {
      if (Functions.MOBIUS.i(best[k]) != 0) {
        add(Z.valueOf(k));
      }
    }
  }
}
