package irvine.oeis.a381;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a056.A056239;

/**
 * A381078 Number of multisets that can be obtained by partitioning the prime indices of n into a multiset of sets (set multipartition) and taking their sums.
 * @author Gregory Morse
 */
public class A381078 extends Sequence1 {

  /** Restrictions on the block sums. */
  protected enum Sums {
    ANY, DISTINCT, EQUAL
  }

  private final Predicate<Z> mAllowed;
  private final boolean mDistinct;
  private final Sums mSums;
  private final boolean mCountPartitions;
  private final A056239 mWeight = new A056239();
  private long mN;

  protected A381078(final Predicate<Z> allowed, final boolean distinct, final Sums sums, final boolean countPartitions) {
    mAllowed = allowed;
    mDistinct = distinct;
    mSums = sums;
    mCountPartitions = countPartitions;
  }

  /** Construct the sequence. */
  public A381078() {
    this(Predicates.SQUARE_FREE::is, false, Sums.ANY, false);
  }

  // A block is encoded by its product of primes. Choose these products in sorted order.
  private Z count(final Z n, final Z[] choices, final int first, final List<Z> sums, final Set<List<Z>> seen) {
    if (n.isOne()) {
      if (mCountPartitions) {
        return Z.ONE;
      }
      final List<Z> key = new ArrayList<>(sums);
      Collections.sort(key);
      return seen.add(key) ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    for (int k = first; k < choices.length; ++k) {
      final Z d = choices[k];
      final Z[] qr = n.divideAndRemainder(d);
      if (qr[1].isZero() && (qr[0].isOne() || qr[0].compareTo(d) >= 0)) {
        final Z w = mWeight.a(d);
        if ((mSums == Sums.DISTINCT && sums.contains(w)) || (mSums == Sums.EQUAL && !sums.isEmpty() && !w.equals(sums.get(0)))) {
          continue;
        }
        sums.add(w);
        total = total.add(count(qr[0], choices, mDistinct ? k + 1 : k, sums, seen));
        sums.remove(sums.size() - 1);
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final Z[] choices = Arrays.stream(Jaguar.factor(n).divisorsSorted()).filter(d -> !d.isOne() && mAllowed.test(d)).toArray(Z[]::new);
    return count(n, choices, 0, new ArrayList<>(), new HashSet<>());
  }
}
