package irvine.oeis.a348;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A348575 Irregular triangle read by rows: T(n, k) = T(n, k-1) + k - 1 if digsum(T(n, k-1)) is already in the sequence, otherwise start a new row with T(n+1, 1) = digsum(T(n, k-1)); T(1, 1) = 1.
 * @author Gregory Morse
 */
public class A348575 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mTerm = Z.ONE;
  private long mK = 1;

  @Override
  public Z next() {
    final Z res = mTerm;
    mSeen.add(res);
    final Z sum = Functions.DIGIT_SUM.z(res);
    if (mSeen.contains(sum)) {
      mTerm = res.add(mK++);
    } else {
      mTerm = sum;
      mK = 1;
    }
    return res;
  }
}
