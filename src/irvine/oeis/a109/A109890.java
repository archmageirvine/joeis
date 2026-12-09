package irvine.oeis.a109;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109890 a(1)=1; for n&gt;1, a(n) is the smallest number not already present which is a divisor or a multiple of a(1)+...+a(n-1).
 * @author Gregory Morse
 */
public class A109890 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mMissing = Z.ONE;
  private Z mSum = Z.ZERO;

  /**
   * Least positive integer not yet generated.
   * @return least missing value
   */
  public Z leastUnused() {
    return mMissing;
  }

  /**
   * Sum of the terms already generated.
   * @return current sum
   */
  public Z sum() {
    return mSum;
  }

  @Override
  public Z next() {
    Z term;
    if (mSum.compareTo(Z.ONE) <= 0) {
      term = mSum.add(1);
    } else {
      // The sum itself exceeds every earlier term once two terms exist.
      // Hence there is always a divisor candidate before any larger multiple.
      term = mSum;
      for (final Z d : Jaguar.factor(mSum).divisors()) {
        if (d.compareTo(mMissing) >= 0 && !mUsed.contains(d)) {
          term = term.min(d);
        }
      }
    }
    mUsed.add(term);
    while (mUsed.remove(mMissing)) {
      mMissing = mMissing.add(1);
    }
    mSum = mSum.add(term);
    return term;
  }
}
