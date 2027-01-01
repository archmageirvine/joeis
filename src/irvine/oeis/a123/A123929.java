package irvine.oeis.a123;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A123929 Simili-primes of order 2.
 * @author Gregory Morse
 */
public class A123929 extends Sequence1 {

  private final Map<Long, Long> mSieve = new HashMap<>();
  private final int mOrder;
  private long mN = 1;

  /** Construct the sequence. */
  public A123929() {
    this(2);
  }

  /**
   * Simili-primes of the specified order.
   * @param order number of surviving candidates per selection
   */
  protected A123929(final int order) {
    mOrder = order;
  }

  // Schedule the next multiple not already struck out by another atom.
  private void strike(final long step) {
    long multiple = mN;
    do {
      multiple += step;
    } while (mSieve.putIfAbsent(multiple, step) != null);
  }

  @Override
  public Z next() {
    int remaining = mOrder;
    while (true) {
      final Long step = mSieve.remove(++mN);
      if (step != null) {
        strike(step);
      } else if (--remaining == 0) {
        strike(mN);
        return Z.valueOf(mN);
      }
    }
  }
}
