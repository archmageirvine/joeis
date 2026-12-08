package irvine.oeis.a347;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a342.A342585;

/**
 * A347316 Irregular triangle read by rows: T(n,k) = number of times k appears in n-th row of A342585, n &gt;= 0.
 * @author Gregory Morse
 */
public class A347316 extends AbstractSequence {

  /** Construct the sequence. */
  public A347316() {
    super(0);
  }

  private final Sequence mA = new A342585();
  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mK = Z.ZERO;
  private Z mMax = Z.NEG_ONE;
  @Override
  public Z next() {
    if (mK.compareTo(mMax) > 0) {
      mCounts.clear();
      mK = Z.ZERO;
      mMax = Z.ZERO;
      Z t;
      do {
        t = mA.next();
        mCounts.merge(t, Z.ONE, Z::add);
        mMax = mMax.max(t);
      } while (!t.isZero());
    }
    final Z count = mCounts.getOrDefault(mK, Z.ZERO);
    mK = mK.add(1);
    return count;
  }
}
