package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.TreeSet;
import java.util.function.LongBinaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Finite closure of a set under prime values of a symmetric binary operation.
 * @author Gregory Morse
 */
public class FinitePrimeClosure extends FiniteSequence {

  private static TreeSet<Z> closure(final LongBinaryOperator op, final long[] seeds) {
    final Fast prime = new Fast();
    final TreeSet<Z> set = new TreeSet<>();
    final ArrayList<Long> terms = new ArrayList<>();
    for (final long seed : seeds) {
      if (set.add(Z.valueOf(seed))) {
        terms.add(seed);
      }
    }
    // Process each pair once, when the later of its two members is reached.
    for (int k = 0; k < terms.size(); ++k) {
      for (int j = 0; j <= k; ++j) {
        final long n = op.applyAsLong(terms.get(k), terms.get(j));
        if (prime.isPrime(n) && set.add(Z.valueOf(n))) {
          terms.add(n);
        }
      }
    }
    return set;
  }

  /**
   * Construct the sequence.
   * @param op symmetric operation whose values on the closure fit in a long
   * @param seeds initial set
   */
  protected FinitePrimeClosure(final LongBinaryOperator op, final long... seeds) {
    super(1, FINITE, closure(op, seeds));
  }
}
