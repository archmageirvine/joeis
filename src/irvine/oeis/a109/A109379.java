package irvine.oeis.a109;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000961;
import irvine.oeis.a001.A001228;
import irvine.util.Pair;

/**
 * A109379 Orders of non-cyclic simple groups (with repetition).
 * @author Gregory Morse
 */
public class A109379 extends Sequence1 {

  private final boolean mAlternating;
  private final boolean mLinear;
  private final List<Z> mOrders = new ArrayList<>();
  private Z mLow = Z.ONE;
  private Z mHigh = Z.ONE;
  private int mPos = 0;

  /** Construct the sequence. */
  public A109379() {
    this(true, true);
  }

  /**
   * Enumerate orders using the classification of finite simple groups.
   * @param alternating include alternating groups
   * @param linear include groups represented only as PSL(2,q)
   */
  public A109379(final boolean alternating, final boolean linear) {
    mAlternating = alternating;
    mLinear = linear;
  }

  private void add(final Z order) {
    if (order.compareTo(mLow) > 0 && order.compareTo(mHigh) <= 0) {
      mOrders.add(order);
    }
  }

  private Z product(final Z q, final int exponent, final int... degrees) {
    Z res = q.pow(exponent);
    for (final int d : degrees) {
      res = res.multiply(q.pow(Math.abs(d)).subtract(d > 0 ? 1 : -1));
    }
    return res;
  }

  private void classical(final Z q) {
    Z linear = Z.ONE;
    Z unitary = Z.ONE;
    for (int n = 2; ; ++n) {
      final Z t = q.pow(n - 1);
      if (linear.multiply(t).compareTo(mHigh) > 0) {
        break;
      }
      final Z u = t.multiply(q);
      linear = linear.multiply(t).multiply(u.subtract(1));
      unitary = unitary.multiply(t).multiply(u.subtract((n & 1) == 0 ? 1 : -1));
      // PSL(2,4), PSL(2,5), PSL(2,9) and PSL(4,2) are alternating;
      // PSL(2,7) is counted as PSL(3,2).
      if (n == 2 ? mLinear && q.compareTo(Z.valueOf(7)) > 0 && !q.equals(Z.valueOf(9)) : n != 4 || !q.equals(Z.TWO)) {
        add(linear.divide(q.subtract(1).gcd(n)));
      }
      // PSU(4,2) is counted as PSp(4,3).
      if (n >= 3 && (n > 4 || !q.equals(Z.TWO))) {
        add(unitary.divide(q.add(1).gcd(n)));
      }
    }
    Z bc = Z.ONE;
    for (int n = 1; bc.compareTo(mHigh) <= 0; ++n) {
      final Z t = q.pow(n);
      final Z d = bc.multiply(q.pow(n - 1));
      if (n >= 4) {
        add(d.multiply(t.subtract(1)).divide(t.subtract(1).gcd(4)));
        add(d.multiply(t.add(1)).divide(t.add(1).gcd(4)));
      }
      bc = d.multiply(t).multiply(t.square().subtract(1));
      if (n >= 2 && (n > 2 || !q.equals(Z.TWO))) {
        final Z order = bc.divide(q.subtract(1).gcd(2));
        add(order);
        if (n >= 3 && q.isOdd()) {
          add(order); // B and C are distinct for odd q.
        }
      }
    }
  }

  private void exceptional(final Z q, final long prime, final long power) {
    if ((power & 1) != 0) {
      if (prime == 2) {
        if (power > 1) {
          add(product(q, 2, -2, 1)); // Suzuki
        }
        add(product(q, 12, 1, -3, 4, -6).divide(power == 1 ? 2 : 1)); // Tits at q=2
      } else if (prime == 3 && power > 1) {
        add(product(q, 3, 1, -3));
      }
    }
    if (!q.equals(Z.TWO)) {
      add(product(q, 6, 2, 6)); // G2
    }
    add(product(q, 12, 2, 6).multiply(q.pow(8).add(q.pow(4)).add(1))); // triality
    add(product(q, 24, 2, 6, 8, 12));
    add(product(q, 36, 2, 5, 6, 8, 9, 12).divide(q.subtract(1).gcd(3)));
    add(product(q, 36, 2, -5, 6, 8, -9, 12).divide(q.add(1).gcd(3)));
    add(product(q, 63, 2, 6, 8, 10, 12, 14, 18).divide(q.subtract(1).gcd(2)));
    add(product(q, 120, 2, 8, 12, 14, 18, 20, 24, 30));
  }

  private void fill() {
    mOrders.clear();
    mPos = 0;
    mLow = mHigh;
    mHigh = mHigh.shiftLeft(4);
    if (mAlternating) {
      Z order = Functions.FACTORIAL.z(5).divide2();
      for (int n = 6; order.compareTo(mHigh) <= 0; ++n) {
        add(order);
        order = order.multiply(n);
      }
    }
    final A001228 sporadic = new A001228();
    Z s;
    while ((s = sporadic.next()) != null && s.compareTo(mHigh) <= 0) {
      add(s);
    }
    final A000961 powers = new A000961();
    powers.next();
    while (true) {
      final Map.Entry<Z, Pair<Long, Long>> entry = powers.nextEntry();
      final Z q = entry.getKey();
      // PSL(2,q) has order at least q^3/4; all other families exceed q^5/4.
      if (q.pow(mLinear ? 3 : 5).compareTo(mHigh.multiply(4)) > 0) {
        break;
      }
      classical(q);
      if (q.pow(5).compareTo(mHigh.multiply(4)) <= 0) {
        exceptional(q, entry.getValue().left(), entry.getValue().right());
      }
    }
    Collections.sort(mOrders);
  }

  @Override
  public Z next() {
    while (mPos == mOrders.size()) {
      fill();
    }
    return mOrders.get(mPos++);
  }
}
