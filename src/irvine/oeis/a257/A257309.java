package irvine.oeis.a257;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A257309 Perfect hyper-4 powers: a^^b, where b &lt;&gt; 1.
 * @author Gregory Morse
 */
public class A257309 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mBase = 1;
  private Z mLast = Z.ONE;

  {
    mPending.add(Z.ZERO);
    mPending.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (mPending.isEmpty()) {
      // Fill the interval between consecutive self-powers.
      final Z high = Z.valueOf(++mBase).pow(mBase);
      mPending.add(high);
      for (int k = 2; k < mBase; ++k) {
        final Z base = Z.valueOf(k);
        Z t = base.pow(k);
        if (t.compareTo(high.bitLength()) >= 0) {
          break;
        }
        while (t.compareTo(high.bitLength()) < 0) {
          t = base.pow(t.intValueExact());
          if (t.compareTo(mLast) > 0 && t.compareTo(high) <= 0) {
            mPending.add(t);
          }
        }
      }
      mLast = high;
    }
    return mPending.pollFirst();
  }
}
