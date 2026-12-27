package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.GreedyDivisorWalk;

/**
 * A281978 Lexicographically earliest sequence of distinct terms such that, for any n&gt;0, a(2n) is divisible by a(2n-1) and by a(2n+1).
 * @author Gregory Morse
 */
public class A281978 extends GreedyDivisorWalk {

  private Z mPending = null;

  /** Construct the sequence. */
  public A281978() {
    super(false);
  }

  @Override
  protected Z select(final Z n) {
    if (mPending != null) {
      final Z t = mPending;
      mPending = null;
      return t;
    }
    for (Z m = n.multiply2(); ; m = m.add(n)) {
      if (!used(m)) {
        final Z d = least(m);
        if (!d.equals(m)) {
          mPending = d;
          return m;
        }
      }
    }
  }
}
