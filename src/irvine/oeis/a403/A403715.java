package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403715 Number of subsets of {1..n} such that no nonempty subset has a product that is a perfect square.
 * @author Sean A. Irvine
 */
public class A403715 extends Sequence0 {

  private int mN = -1;

  /**
   * Add a vector to a reduced GF(2) basis.
   * @param basis existing basis
   * @param v vector to add
   * @return new basis, or null if dependent
   */
  private static List<Z> add(final List<Z> basis, Z v) {
    for (final Z b : basis) {
      if (v.testBit(b.bitLength() - 1)) {
        v = v.xor(b);
      }
    }
    if (v.signum() == 0) {
      return null;
    }

    final int h = v.bitLength() - 1;
    final List<Z> result = new ArrayList<>();
    for (final Z b : basis) {
      result.add(b.testBit(h) ? b.xor(v) : b);
    }
    result.add(v);
    result.sort(Collections.reverseOrder());
    return result;
  }

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ONE;
    }

    // Sieve of smallest prime factors.
    final int[] spf = new int[mN + 1];
    final List<Integer> primes = new ArrayList<>();
    for (int p = 2; p <= mN; ++p) {
      if (spf[p] == 0) {
        spf[p] = p;
        primes.add(p);
      }
      for (final int q : primes) {
        if (q > spf[p] || (long) p * q > mN) {
          break;
        }
        spf[p * q] = q;
      }
    }

    // Prime -> bit position.
    final int[] primeIndex = new int[mN + 1];
    for (int i = 0; i < primes.size(); ++i) {
      primeIndex[primes.get(i)] = i;
    }

    // Count occurrences of each nonzero parity vector.
    final Map<Z, Integer> count = new HashMap<>();
    for (int k = 2; k <= mN; ++k) {
      int m = k;
      Z v = Z.ZERO;

      while (m > 1) {
        final int p = spf[m];
        int e = 0;
        do {
          m /= p;
          ++e;
        } while (m > 1 && spf[m] == p);

        if ((e & 1) != 0) {
          v = v.setBit(primeIndex[p]);
        }
      }

      if (v.signum() != 0) {
        count.merge(v, 1, Integer::sum);
      }
    }

    // Process vectors in descending order.
    final List<Z> vectors = new ArrayList<>(count.keySet());
    vectors.sort(Collections.reverseOrder());
    // Basis -> number of ways to obtain that basis.
    Map<List<Z>, Z> states = new HashMap<>();
    states.put(Collections.emptyList(), Z.ONE);
    for (final Z v : vectors) {
      final int h = v.bitLength() - 1;
      // Discard basis vectors whose highest bit is above h.
      final Map<List<Z>, Z> merged = new HashMap<>();
      for (final Map.Entry<List<Z>, Z> entry : states.entrySet()) {
        final List<Z> key = new ArrayList<>();
        for (final Z b : entry.getKey()) {
          if (b.bitLength() - 1 <= h) {
            key.add(b);
          }
        }
        merged.merge(key, entry.getValue(), Z::add);
      }
      states = merged;

      // Either do not select v, or select one of its occurrences.
      final Map<List<Z>, Z> next = new HashMap<>(states);
      final int multiplicity = count.get(v);
      for (final Map.Entry<List<Z>, Z> entry : states.entrySet()) {
        final List<Z> nb = add(entry.getKey(), v);
        if (nb != null) {
          next.merge(nb, entry.getValue().multiply(Z.valueOf(multiplicity)), Z::add);
        }
      }
      states = next;
    }

    // Sum over all possible independent subsets.
    Z result = Z.ZERO;
    for (final Z c : states.values()) {
      result = result.add(c);
    }
    return result;
  }
}
