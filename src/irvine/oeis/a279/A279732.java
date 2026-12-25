package irvine.oeis.a279;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A279732 Lexicographically least strictly increasing sequence such that, for any n&gt;0, Sum_{k=1..n} a(k) can be computed without carries in factorial base.
 * @author Gregory Morse
 */
public class A279732 extends Sequence1 {

  private Z mPrev = Z.ZERO;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final List<Z> previous = ZUtils.factorialBaseList(mPrev);
    final List<Z> used = ZUtils.factorialBaseList(mSum);
    final int[] limit = new int[previous.size()];
    int pivot = -1;
    for (int k = 0; k < limit.length; ++k) {
      final int j = k + used.size() - previous.size();
      limit[k] = limit.length - k - (j < 0 ? 0 : used.get(j).intValueExact());
      final int d = previous.get(k).intValueExact();
      if (d > limit[k]) {
        break;
      }
      if (d < limit[k]) {
        pivot = k;
      }
    }
    if (pivot < 0) {
      mPrev = Functions.FACTORIAL.z(previous.size() + 1L);
    } else {
      previous.set(pivot, previous.get(pivot).add(1));
      for (int k = pivot + 1; k < previous.size(); ++k) {
        previous.set(k, Z.ZERO);
      }
      mPrev = FactorialDigitArithmetic.value(previous);
    }
    mSum = mSum.add(mPrev);
    return mPrev;
  }
}
