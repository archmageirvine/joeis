package irvine.oeis.a376;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;

/**
 * A376719 Number of perfect powers m &lt;= n such that rad(m) | n, where rad = A007947.
 * @author Gregory Morse
 */
public class A376719 extends Sequence1 {

  private final Sequence mSeq;
  private final Map<Z, Long> mCounts = new HashMap<>();
  private Z mN = Z.ZERO;
  private Z mNext;

  /**
   * Count earlier terms whose radicals divide the index.
   * @param seq increasing sequence of positive integers
   */
  protected A376719(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A376719() {
    this(new A001597());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mNext == null) {
      mNext = mSeq.next();
    }
    if (mN.equals(mNext)) {
      mCounts.merge(Functions.RAD.z(mN), 1L, Long::sum);
      mNext = null;
    }
    long count = 0;
    for (final Map.Entry<Z, Long> e : mCounts.entrySet()) {
      if (mN.mod(e.getKey()).isZero()) {
        count += e.getValue();
      }
    }
    return Z.valueOf(count);
  }
}
