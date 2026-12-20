package irvine.oeis.a139;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A139412 Numbers n such that phi(n)=10^phi(d_1)+10^phi(d_2)+...+10^phi(d_k) where d_1d_2...d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A139412 extends FiniteSequence {

  private static TreeSet<Z> solve() {
    final TreeSet<Z> terms = new TreeSet<>();
    final long[] weights = new long[10];
    for (int d = 0; d < weights.length; ++d) {
      weights[d] = Z.TEN.pow(Functions.PHI.l(d)).longValueExact();
    }
    // With k digits, n/phi(n) <= omega(n) + 1 <= 4k + 1, since
    // the i-th prime factor is at least i+1. For k >= 10 this gives
    // phi(n) >= 10^(k-1)/(4k+1) > k * 10^6.
    TreeSet<Long> sums = new TreeSet<>();
    sums.add(0L);
    for (int k = 1; k <= 9; ++k) {
      final TreeSet<Long> next = new TreeSet<>();
      for (final long s : sums) {
        for (final long w : weights) {
          next.add(s + w);
        }
      }
      sums = next;
      for (final long target : sums) {
        for (final Z n : InverseEuler.inversePhi(target)) {
          long sum = 0;
          for (long m = n.longValueExact(); m != 0; m /= 10) {
            sum += weights[(int) (m % 10)];
          }
          if (sum == target) {
            terms.add(n);
          }
        }
      }
    }
    return terms;
  }

  /** Construct the sequence. */
  public A139412() {
    super(1, FINITE, solve());
  }
}
