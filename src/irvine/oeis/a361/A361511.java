package irvine.oeis.a361;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361511 a(1) = 1. Thereafter if a(n-1) is a novel term, a(n) = d(a(n-1)); otherwise, if a(n-1) is the t-th non-novel term, a(n) = a(n-1) + d(a(t)), where d is the divisor function A000005.
 * @author Gregory Morse
 */
public class A361511 extends Sequence1 {

  private final Map<Z, Z> mDivisors = new HashMap<>();
  private final Queue<Z> mPending = new ArrayDeque<>();
  private Z mTerm = Z.ONE;

  @Override
  public Z next() {
    final Z term = mTerm;
    final Z d = mDivisors.get(term);
    if (d == null) {
      mTerm = Functions.SIGMA0.z(term);
      mDivisors.put(term, mTerm);
      mPending.add(mTerm);
    } else {
      // The t-th repeat consumes d(a(t)); only unconsumed counts are needed.
      mPending.add(d);
      mTerm = term.add(mPending.remove());
    }
    return term;
  }
}
