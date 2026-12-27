package irvine.oeis.a103;

import java.util.TreeSet;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A103174 Numbers k with increasing digits such that the digits of k appear among the digits of the k-th prime number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A103174 extends FiniteSequence {

  /** Construct the sequence. */
  public A103174() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> set = new TreeSet<>();
    for (int mask = 1; mask < 1 << 9; ++mask) {
      int n = 0;
      for (int d = 1; d <= 9; ++d) {
        if ((mask & (1 << (d - 1))) != 0) {
          n = 10 * n + d;
        }
      }
      set.add(n);
    }
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    int index = 0;
    for (final int n : set) {
      while (++index < n) {
        primes.nextPrime();
      }
      final int mask = Functions.SYNDROME.i(n);
      if ((Functions.SYNDROME.i(primes.nextPrime()) & mask) == mask) {
        add(Z.valueOf(n));
      }
    }
  }
}
