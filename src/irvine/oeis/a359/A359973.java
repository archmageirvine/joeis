package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A359973 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, the concatenation of the decimal digits of n and a(n) or of a(n) and n yields a prime number.
 * @author Gregory Morse
 */
public class A359973 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A359973() {
    super(1, 1);
  }

  private static boolean prime(final int a, final int b) {
    if ((b & 1) == 0 || b % 5 == 0) {
      return false;
    }
    long scale = 10;
    while (scale <= b) {
      scale *= 10;
    }
    return a <= (Long.MAX_VALUE - b) / scale ? Predicates.PRIME.is(a * scale + b) : Predicates.PRIME.is(Z.valueOf(a).multiply(scale).add(b));
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return ((n + (long) k) % 3 != 0) && (prime(n, k) || prime(k, n));
  }
}
