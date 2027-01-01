package irvine.oeis.a171;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a181.A181391;

/**
 * A171898 Forward van Eck transform of A181391.
 * @author Gregory Morse
 */
public class A171898 extends Sequence1 {

  private final A181391 mSeq = new A181391();
  private final Map<Long, Z> mDistances = new HashMap<>();
  private long mN;
  private long mK;

  @Override
  public Z next() {
    ++mN;
    while (!mDistances.containsKey(mN)) {
      final Z distance = mSeq.next();
      if (!distance.isZero()) {
        mDistances.put(mK - distance.longValueExact(), distance);
      }
      ++mK;
    }
    return mDistances.remove(mN);
  }
}
