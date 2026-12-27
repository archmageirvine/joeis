package irvine.oeis.a107;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107930 Least number m such that m and m-th prime have only one common digit = n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A107930 extends FiniteSequence {

  /** Construct the sequence. */
  public A107930() {
    super(0, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final long[] first = new long[10];
    int missing = first.length;
    long p = 1;
    for (int m = 1; missing != 0; ++m) {
      p = prime.nextPrime(p);
      final int both = Functions.SYNDROME.i(p) & Functions.SYNDROME.i(m);
      if (Integer.bitCount(both) == 1) {
        final int d = Integer.numberOfTrailingZeros(both);
        if (first[d] == 0) {
          first[d] = m;
          --missing;
        }
      }
    }
    for (final long m : first) {
      add(Z.valueOf(m));
    }
  }
}
