package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A347144 a(n) is the smallest number whose square uses all the digits but n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A347144 extends FiniteSequence {

  /** Construct the sequence. */
  public A347144() {
    super(0, FINITE, new int[0]);
    final long[] first = new long[10];
    int remaining = first.length;
    for (long k = 10000; remaining > 0; ++k) {
      final int missing = 1023 ^ Functions.SYNDROME.i(k * k);
      if (Integer.bitCount(missing) == 1) {
        final int d = Integer.numberOfTrailingZeros(missing);
        if (first[d] == 0) {
          first[d] = k;
          --remaining;
        }
      }
    }
    for (final long k : first) {
      add(Z.valueOf(k));
    }
  }
}
