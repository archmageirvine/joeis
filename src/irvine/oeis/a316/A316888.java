package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316888 Heinz numbers of aperiodic integer partitions into relatively prime parts whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316888 extends HeinzPartitionSequence {

  static boolean coprime(final int[] p) {
    int g = 0;
    for (final int k : p) {
      g = Functions.GCD.i(g, k);
    }
    return g == 1;
  }

  static boolean aperiodic(final int[] p) {
    int g = 0;
    int i = 0;
    while (i < p.length) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      g = Functions.GCD.i(g, i - start);
    }
    return g == 1;
  }

  /** Construct the sequence. */
  public A316888() {
    super(false, p -> coprime(p) && aperiodic(p) && A316855.reciprocalSum(p).equals(Q.ONE));
  }
}
