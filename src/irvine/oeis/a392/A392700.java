package irvine.oeis.a392;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A392700 Nonprime numbers k such that if the least prime index of k is x, then all subsequent prime indices are 2x.
 * @author Gregory Morse
 */
public class A392700 extends Sequence1 {

  private final TreeMap<Z, Z> mPowers = new TreeMap<>();
  private int mIndex;
  private Z mFirst;

  @Override
  public Z next() {
    if (mIndex == 0) {
      mIndex = 1;
      mFirst = Functions.PRIME.z(1).multiply(Functions.PRIME.z(2));
      return Z.ONE;
    }
    // Merge the increasing lists prime(i) * prime(2i)^j, j >= 1.
    if (mPowers.isEmpty() || mFirst.compareTo(mPowers.firstKey()) < 0) {
      mPowers.put(mFirst, Functions.PRIME.z(2L * mIndex));
      ++mIndex;
      mFirst = Functions.PRIME.z(mIndex).multiply(Functions.PRIME.z(2L * mIndex));
    }
    final Map.Entry<Z, Z> entry = mPowers.pollFirstEntry();
    mPowers.put(entry.getKey().multiply(entry.getValue()), entry.getValue());
    return entry.getKey();
  }
}
