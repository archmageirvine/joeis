package irvine.oeis.a341;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A341696 The cumulative sum (1st digit + 2nd digit + 3rd digit + ... + n-th digit of the sequence) is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A341696 extends FiniteSequence {

  /** Construct the sequence. */
  public A341696() {
    super(1, FINITE, new int[0]);
    final Fast primes = new Fast();
    final Set<Integer> used = new HashSet<>();
    int sum = 0;
    while (primes.nextPrime(sum) <= sum + 9) {
      search:
      for (int k = 1; ; ++k) {
        if (!used.contains(k)) {
          int s = sum;
          for (final char c : String.valueOf(k).toCharArray()) {
            s += c - '0';
            if (!primes.isPrime(s)) {
              continue search;
            }
          }
          add(Z.valueOf(k));
          used.add(k);
          sum = s;
          break;
        }
      }
    }
  }
}
