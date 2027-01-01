package irvine.oeis.a365;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A365742 Length of the largest subset of 1,...,n on which the Euler totient function phi A000010 is constant.
 * @author Gregory Morse
 */
public class A365742 extends Sequence1 {

  private final Map<Z, Integer> mCounts = new HashMap<>();
  private int mMax = 0;
  private long mN = 0;

  @Override
  public Z next() {
    mMax = Math.max(mMax, mCounts.merge(Functions.PHI.z(++mN), 1, Integer::sum));
    return Z.valueOf(mMax);
  }
}
