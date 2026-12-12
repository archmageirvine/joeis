package irvine.oeis.a403;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403076 Number of subsets of {0..n} that contain the bitwise AND of any two of their elements.
  * @author Sean A. Irvine
 */
public class A403076 extends Sequence0 {

  // Cf. A402241 (basically the same code)

  private int mN = -1;
  private Map<State, Z> mCache;

  private static final class State {
    private final int mY;
    private final Z mForced;
    private final Z mRes;

    private State(final int y, final Z forced, final Z res) {
      mY = y;
      mForced = forced;
      mRes = res;
    }

    @Override
    public int hashCode() {
      return 31 * (31 * mY + mForced.hashCode()) + mRes.hashCode();
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mY == other.mY && mForced.equals(other.mForced) && mRes.equals(other.mRes);
    }
  }

  /**
   * Reduce residues to the number of bits needed for the next level.
   * @param res current residues
   * @param y current level
   * @return reduced residues
   */
  private Z reduce(final Z res, final int y) {
    final int l = 32 - Integer.numberOfLeadingZeros(y - 1);
    final int mask = (1 << l) - 1;
    Z result = Z.ZERO;
    Z r = res;
    while (!r.isZero()) {
      final int bit = r.getLowestSetBit();
      r = r.clearBit(bit);
      result = result.setBit(bit & mask);
    }
    return result;
  }

  /**
   * Count valid subsets.
   * @param y current number
   * @param forced numbers that must be included
   * @param res residues of previously chosen numbers
   * @return number of completions
   */
  private Z count(final int y, final Z forced, final Z res) {
    if (y == 0) {
      return forced.testBit(0) ? Z.ONE : Z.TWO;
    }

    final State key = new State(y, forced, res);
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }

    final Z low = Z.ONE.shiftLeft(y).subtract(Z.ONE);
    final Z reduced = reduce(res, y);
    Z total = Z.ZERO;

    // Option 1: Do not include y.
    if (!forced.testBit(y)) {
      total = count(y - 1, forced.and(low), reduced);
    }

    // Option 2: Include y.
    Z newForced = forced;
    Z r = res;
    while (!r.isZero()) {
      final int bit = r.getLowestSetBit();
      r = r.clearBit(bit);
      final int w = y & bit;
      if (w != y) {
        newForced = newForced.setBit(w);
      }
    }

    final Z newRes = res.setBit(y);
    total = total.add(count(y - 1, newForced.and(low), reduce(newRes, y)));

    mCache.put(key, total);
    return total;
  }

  @Override
  public Z next() {
    ++mN;
    mCache = new HashMap<>();
    return count(mN, Z.ZERO, Z.ZERO);
  }
}
