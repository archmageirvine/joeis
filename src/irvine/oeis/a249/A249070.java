package irvine.oeis.a249;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence0;

/**
 * A249070 a(n+1) gives the number of occurrences of the maximum digit of a(n) in factorial base (i.e., A246359(a(n))) so far amongst the factorial base representations of all the terms up to and including a(n), with a(0)=0.
 * @author Gregory Morse
 */
public class A249070 extends Sequence0 {

  private final Map<Z, Long> mCounts = new HashMap<>();
  private Z mTerm = Z.ZERO;

  @Override
  public Z next() {
    final Z result = mTerm;
    final List<Z> digits = ZUtils.factorialBaseList(result);
    if (digits.isEmpty()) {
      digits.add(Z.ZERO);
    }
    for (final Z d : digits) {
      mCounts.merge(d, 1L, Long::sum);
    }
    mTerm = Z.valueOf(mCounts.get(Collections.max(digits)));
    return result;
  }
}
