package irvine.oeis.a360;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A360040 Prime numbers missing from A359136: prime numbers for which none of the nontrivial permutations of its digits (permitting leading zeros) produces a prime number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A360040 extends FiniteSequence {

  protected A360040(final boolean leadingZeros) {
    super(1, FINITE, new int[0]);
    // Swapping two identical digits already preserves primality.
    // For each set of distinct digits retain the unique prime permutation.
    final Fast prime = new Fast();
    final TreeSet<Long> terms = new TreeSet<>();
    for (int mask = 1; mask < 1 << 10; ++mask) {
      final int[] digits = new int[Integer.bitCount(mask)];
      int j = 0;
      int sum = 0;
      for (int d = 0; d < 10; ++d) {
        if ((mask & (1 << d)) != 0) {
          digits[j++] = d;
          sum += d;
        }
      }
      if (sum != 3 && sum % 3 == 0) {
        continue;
      }
      final Permutation perm = new Permutation(digits);
      int[] a;
      long found = 0;
      while ((a = perm.next()) != null) {
        if (leadingZeros || a[0] != 0) {
          long n = 0;
          for (final int d : a) {
            n = 10 * n + d;
          }
          if (prime.isPrime(n)) {
            if (found != 0 || a[0] == 0) {
              found = 0;
              break;
            }
            found = n;
          }
        }
      }
      if (found != 0) {
        terms.add(found);
      }
    }
    for (final long n : terms) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A360040() {
    this(true);
  }
}
