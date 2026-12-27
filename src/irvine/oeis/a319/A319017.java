package irvine.oeis.a319;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A319017 Prime numbers which satisfy the regex m1{1,m1}m2{1,m2}m3{1,m3}m4{1,m4}m5{1,m5} where mi are one-digit Lucas numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A319017 extends FiniteSequence {

  private static void search(final TreeSet<Long> values, final Fast prime, final int k, final long n) {
    final int d = Functions.LUCAS.i(k);
    if (d >= 10) {
      if (prime.isPrime(n)) {
        values.add(n);
      }
    } else {
      long m = n;
      for (int i = 0; i < d; ++i) {
        m = 10 * m + d;
        search(values, prime, k + 1, m);
      }
    }
  }

  /** Construct the sequence. */
  public A319017() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> values = new TreeSet<>();
    search(values, new Fast(), 0, 0);
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }
}
