package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.HashMap;
import java.util.Map;

/**
 * A354606 a(1) = 1; for n &gt; 1, a(n) is number of terms in the first n-1 terms of the sequence that have the same number of divisors as a(n-1).
 * @author Gregory Morse
 */
public class A354606 extends Sequence1 {

  private final Map<Z, Z> mCounts = new HashMap<>();
  private Z mValue = null;

  @Override
  public Z next() {
    if (mValue == null) {
      mValue = Z.ONE;
    } else {
      mValue = mCounts.merge(Functions.SIGMA0.z(mValue), Z.ONE, Z::add);
    }
    return mValue;
  }
}
