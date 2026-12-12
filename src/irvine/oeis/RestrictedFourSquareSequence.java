package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Count ordered representations as sums of four squares subject to a coordinate condition.
 * @author Gregory Morse
 */
public class RestrictedFourSquareSequence extends AbstractSequence {

  /** A condition on the four coordinates. */
  @FunctionalInterface
  public interface Condition {
    /**
     * Test whether the representation is admissible.
     * @param x first coordinate
     * @param y second coordinate
     * @param z third coordinate
     * @param w fourth coordinate
     * @return true if admissible
     */
    boolean test(long x, long y, long z, long w);
  }

  protected static final int SIGNED_X = 1;
  protected static final int SIGNED_Y = 2;
  protected static final int SIGNED_Z = 4;
  protected static final int SIGNED_W = 8;

  private final int mMultiplier;
  private final int mAddend;
  private final int mSigned;
  private final Condition mCondition;
  private int mN;
  private long[] mCounts = new long[0];

  protected RestrictedFourSquareSequence(final int offset, final int multiplier, final int addend, final int signed, final Condition condition) {
    super(offset);
    mN = offset - 1;
    mMultiplier = multiplier;
    mAddend = addend;
    mSigned = signed;
    mCondition = condition;
  }

  protected RestrictedFourSquareSequence(final int offset, final int signed, final Condition condition) {
    this(offset, 1, 0, signed, condition);
  }

  private int least(final int maximum, final int flag) {
    return (mSigned & flag) == 0 ? 0 : -maximum;
  }

  private void extend(final int size) {
    final int oldSize = mCounts.length;
    mCounts = Arrays.copyOf(mCounts, size);
    final int bound = Functions.SQRT.i(size - 1);
    // Visit only tuples whose squared norm lies in [oldSize, size).
    for (int x = least(bound, SIGNED_X); x <= bound; ++x) {
      final int xx = x * x;
      final int yBound = Functions.SQRT.i(size - 1 - xx);
      for (int y = least(yBound, SIGNED_Y); y <= yBound; ++y) {
        final int yy = xx + y * y;
        final int zBound = Functions.SQRT.i(size - 1 - yy);
        for (int z = least(zBound, SIGNED_Z); z <= zBound; ++z) {
          final int zz = yy + z * z;
          final int wBound = Functions.SQRT.i(size - 1 - zz);
          final int wMinimum = zz >= oldSize ? 0 : 1 + Functions.SQRT.i(oldSize - 1 - zz);
          for (int w = wMinimum; w <= wBound; ++w) {
            final int norm = zz + w * w;
            if (mCondition.test(x, y, z, w)) {
              ++mCounts[norm];
            }
            if (w != 0 && (mSigned & SIGNED_W) != 0 && mCondition.test(x, y, z, -w)) {
              ++mCounts[norm];
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    final int target = Math.addExact(Math.multiplyExact(mMultiplier, ++mN), mAddend);
    if (target >= mCounts.length) {
      extend(Math.toIntExact(Math.min(Integer.MAX_VALUE, Math.max((long) target + 1, Math.max(32L, 2L * mCounts.length)))));
    }
    return Z.valueOf(mCounts[target]);
  }
}
