package irvine.oeis.transform;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Reverse each equivalence class of primorial digit words of the same length.
 * @author Gregory Morse
 */
public class PrimorialClassReversal extends Sequence0 {

  private final Function<List<Z>, ?> mKey;
  private final Map<Object, Deque<Z>> mClasses = new HashMap<>();
  private int mLength = 0;
  private Z mEnd = Z.ONE;
  private Z mN = Z.ZERO;

  /**
   * Construct the permutation.
   * @param key statistic defining the classes within each length
   */
  protected PrimorialClassReversal(final Function<List<Z>, ?> key) {
    mKey = key;
  }

  @Override
  public Z next() {
    if (mN.isZero()) {
      mN = Z.ONE;
      return Z.ZERO;
    }
    if (mN.equals(mEnd)) {
      mEnd = Functions.PRIMORIAL_COUNT.z(++mLength);
      mClasses.clear();
      for (Z k = mN; k.compareTo(mEnd) < 0; k = k.add(1)) {
        mClasses.computeIfAbsent(mKey.apply(PrimorialDigits.digits(k)), key -> new ArrayDeque<>()).push(k);
      }
    }
    final Z result = mClasses.get(mKey.apply(PrimorialDigits.digits(mN))).pop();
    mN = mN.add(1);
    return result;
  }
}
