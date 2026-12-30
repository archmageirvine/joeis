package irvine.oeis.a269;

import java.util.ArrayList;
import java.util.List;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A269415 a(n) is the smallest positive integer not already in the sequence such that Sum_{i=1..n} digital_sum(a(i)) is prime.
 * @author Gregory Morse
 */
public class A269415 extends Sequence1 {

  private final int mBase;
  private final List<Z> mNext = new ArrayList<>();
  private final List<Z> mFirst = new ArrayList<>();
  private long mSum = 0;

  protected A269415(final int base) {
    mBase = base;
    mFirst.add(Z.ZERO);
    mNext.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A269415() {
    this(10);
  }

  // Increase the rightmost possible digit and repack the remaining sum at the low end.
  private Z advance(final Z n) {
    Z t = n;
    Z place = Z.ONE;
    int sum = 0;
    do {
      sum += t.mod(mBase);
      t = t.divide(mBase);
      place = place.multiply(mBase);
    } while (sum == 0 || t.mod(mBase) == mBase - 1);
    return t.add(1).multiply(place).add(mFirst.get(sum - 1));
  }

  @Override
  public Z next() {
    Z best = null;
    int chosen = 0;
    for (int d = 1; ; ++d) {
      if (d == mNext.size()) {
        // Least number with digit sum d: a leading digit followed by maximal digits.
        final Z first = d < mBase ? Z.valueOf(d) : mFirst.get(d - mBase + 1).multiply(mBase).add(mBase - 1);
        mFirst.add(first);
        mNext.add(first);
      }
      if (best != null && mFirst.get(d).compareTo(best) >= 0) {
        break;
      }
      if ((best == null || mNext.get(d).compareTo(best) < 0) && Predicates.PRIME.is(mSum + d)) {
        best = mNext.get(d);
        chosen = d;
      }
    }
    mSum += chosen;
    mNext.set(chosen, advance(best));
    return best;
  }
}
