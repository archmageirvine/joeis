package irvine.math.partition;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts factorizations for which distinct factors have disjoint prime supports.
 * @author Gregory Morse
 */
public final class CoprimeFactorizations {

  private CoprimeFactorizations() {
  }

  /**
   * Partition the prime support and choose the common multiplicity of each block.
   * @param n positive number to factor
   * @param nonconstant true to require more than one distinct factor
   * @return the number of such factorizations
   */
  public static Z count(final long n, final boolean nonconstant) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] exponent = new int[fs.omega()];
    int i = 0;
    for (final Z p : fs.toZArray()) {
      exponent[i++] = fs.getExponent(p);
    }
    final int size = 1 << exponent.length;
    final int[] gcd = new int[size];
    final Z[] choices = new Z[size];
    final Z[] counts = new Z[size];
    counts[0] = Z.ONE;
    for (int mask = 1; mask < size; ++mask) {
      final int firstBit = mask & -mask;
      gcd[mask] = Functions.GCD.i(gcd[mask ^ firstBit], exponent[Integer.numberOfTrailingZeros(firstBit)]);
      // Repeating the block's factor m times consumes every selected exponent,
      // so m can be any divisor of their greatest common divisor.
      choices[mask] = Functions.SIGMA0.z(gcd[mask]);
      Z total = Z.ZERO;
      final int rest = mask ^ firstBit;
      for (int s = rest; ; s = (s - 1) & rest) {
        total = total.add(choices[s | firstBit].multiply(counts[rest ^ s]));
        if (s == 0) {
          break;
        }
      }
      counts[mask] = total;
    }
    return nonconstant ? counts[size - 1].subtract(size == 1 ? Z.ONE : choices[size - 1]) : counts[size - 1];
  }
}
