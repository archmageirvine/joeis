package irvine.oeis.a181;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;

/**
 * A181810 a(n) = largest number k such that A002182(n)/j is highly composite for each integer j from 1 to k.
 * @author Gregory Morse
 */
public class A181810 extends Sequence1 {
  private final StreamingHighlyCompositeNumbers mNumbers = new StreamingHighlyCompositeNumbers();
  private final Set<Z> mEarlier = new HashSet<>();

  @Override
  public Z next() {
    final Z n = mNumbers.next();
    mEarlier.add(n);
    for (long j = 2; ; ++j) {
      final Z[] division = n.divideAndRemainder(Z.valueOf(j));
      if (!division[1].isZero() || !mEarlier.contains(division[0])) {
        return Z.valueOf(j - 1);
      }
    }
  }
}
