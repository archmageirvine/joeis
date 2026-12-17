package irvine.oeis.a079;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A079016 Suppose p and q = p+12 are primes. Define the difference pattern of (p,q) to be the successive differences of the primes in the range p to q. There are 14 possible difference patterns, namely [12], [2,10], [4,8], [6,6], [8,4], [10,2], [2,4,6], [2,6,4], [4,2,6], [4,6,2], [6,2,4], [6,4,2], [2,4,2,4] and [4,2,4,2]. Sequence gives smallest value of p for each difference pattern, sorted by magnitude.
 * @author Georg Fischer
 */
public class A079016 extends FiniteSequence {

  private static boolean admissible(final Fast prime, final int pattern) {
    for (int q = 3; q <= Integer.bitCount(pattern); q = (int) prime.nextPrime(q)) {
      int residues = 0;
      for (int m = pattern; m != 0; m &= m - 1) {
        residues |= 1 << (Integer.numberOfTrailingZeros(m) % q);
      }
      if (Integer.bitCount(residues) == q) {
        return false;
      }
    }
    return true;
  }

  private static List<Z> firsts(final int gap) {
    final Fast prime = new Fast();
    final List<Z> res = new ArrayList<>();
    final Set<Integer> seen = new HashSet<>();
    final Set<Integer> missing = new HashSet<>();
    // Bit k represents a prime at p + 2k. Both endpoints must occur.
    final int end = 1 << (gap / 2);
    for (int m = end + 1; m < 2 * end; m += 2) {
      if (admissible(prime, m)) {
        missing.add(m);
      }
    }
    // A pattern covering all residues modulo q is possible only for p <= q.
    // Check small primes too, and stop only after witnessing every admissible pattern.
    for (long p = 3; p <= gap || !missing.isEmpty(); p = prime.nextPrime(p)) {
      if (prime.isPrime(p + gap)) {
        int pattern = end + 1;
        for (int k = 2; k < gap; k += 2) {
          if (prime.isPrime(p + k)) {
            pattern |= 1 << (k / 2);
          }
        }
        if (seen.add(pattern)) {
          missing.remove(pattern);
          res.add(Z.valueOf(p));
        }
      }
    }
    return res;
  }

  protected A079016(final int gap) {
    super(1, FINITE, firsts(gap));
  }

  /** Construct the sequence. */
  public A079016() {
    this(12);
  }
}
