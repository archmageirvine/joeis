package irvine.oeis.a403;

import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403377 a(n) is the minimum sum of the factorial arguments in a representation of A001013(n) as a product of factorials.
 * @author Sean A. Irvine
 */
public class A403377 extends Sequence1 {

  // After Felix Huber

  private static class Event implements Comparable<Event> {
    private final Z mValue;
    private final Z mCost;
    private final Z mBase;
    private final Z mFactorial;
    private final int mK;
    private final boolean mFirst;

    Event(final Z value, final Z cost, final Z base, final Z factorial, final int k, final boolean first) {
      mValue = value;
      mCost = cost;
      mBase = base;
      mFactorial = factorial;
      mK = k;
      mFirst = first;
    }

    @Override
    public int compareTo(final Event e) {
      return mValue.compareTo(e.mValue);
    }
  }

  private final PriorityQueue<Event> mQueue = new PriorityQueue<>();
  private Z mValue = Z.ONE;

  private void add(final Z value, final Z base, final int k, final Z factorial) {
    mQueue.add(new Event(value, base.add(k), base, factorial, k, true));
  }

  private void expand(final Z value, final Z cost) {
    add(value.multiply2(), cost, 2, Z.TWO);
  }

  private void process(final Event e) {
    // Another power of the same factorial.
    mQueue.add(new Event(e.mValue.multiply(e.mFactorial), e.mCost.add(e.mK), e.mBase, e.mFactorial, e.mK, false));
    if (e.mFirst) {
      // Start using the next factorial argument.
      final int k = e.mK + 1;
      final Z factorial = e.mFactorial.multiply(k);
      mQueue.add(new Event(e.mValue.multiply(k), e.mBase.add(k), e.mBase, factorial, k, true));
    }
  }

  @Override
  public Z next() {
    if (Z.ONE.equals(mValue)) {
      mValue = null;
      expand(Z.ONE, Z.ZERO);
      return Z.ZERO;
    }
    final Event first = mQueue.poll();
    final Z target = first.mValue;
    Z best = first.mCost;
    process(first);
    while (!mQueue.isEmpty() && mQueue.peek().mValue.equals(target)) {
      final Event e = mQueue.poll();
      if (e.mCost.compareTo(best) < 0) {
        best = e.mCost;
      }
      process(e);
    }
    mValue = target;
    expand(mValue, best);
    return best;
  }
}
