package irvine.oeis.a348;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A348218 Variation on the Inventory Sequence A342585: record the number of previous terms which are divisible by the iterating number, starting at 1, until 0 is recorded, then restart the iterating number from 1. See the Comments.
 * the iterating number, starting at 1, until 0 is recorded, then restart the iterating number from 1. See the
 * Comments.
 * @author Gregory Morse
 */
public class A348218 extends AbstractSequence {

  /** Construct the sequence. */
  public A348218() {
    super(0);
  }

  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mDivisor = Z.ZERO;
  @Override
  public Z next() {
    final Z count = mDivisor.isZero() ? Z.ONE : mCounts.getOrDefault(mDivisor, Z.ZERO);
    mDivisor = count.isZero() ? Z.ONE : mDivisor.isZero() ? Z.ONE : mDivisor.add(1);
    if (!count.isZero()) {
      for (final Z d : Jaguar.factor(count).divisors()) {
        mCounts.merge(d, Z.ONE, Z::add);
      }
    }
    return count;
  }
}
