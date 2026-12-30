package irvine.oeis.a362;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A362015 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that, given the list of primes that form the factors of all previous terms a(1)..a(n-1), is a multiple of the prime in that list which is a factor of the fewest previous terms. If two or more such primes exist the smallest is chosen.
 * @author Gregory Morse
 */
public class A362015 extends LeastUnusedMultipleSequence {

  private final Map<Z, Integer> mCounts = new TreeMap<>();

  /** Construct the sequence. */
  public A362015() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    for (final Z p : Jaguar.factor(j).toZArray()) {
      mCounts.merge(p, 1, Integer::sum);
    }
    int min = Integer.MAX_VALUE;
    Z d = Z.ONE;
    for (final Map.Entry<Z, Integer> e : mCounts.entrySet()) {
      if (e.getValue() < min) {
        min = e.getValue();
        d = e.getKey();
      }
    }
    return multiple(d);
  }
}
