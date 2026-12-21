package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361511 a(1) = 1. Thereafter if a(n-1) is a novel term, a(n) = d(a(n-1)); otherwise, if a(n-1) is the t-th non-novel term, a(n) = a(n-1) + d(a(t)), where d is the divisor function A000005.
 * @author Gregory Morse
 */
public class A361511 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private final Set<Z> mSeen = new HashSet<>();
  private int mReference;

  @Override
  public Z next() {
    final Z term;
    if (mTerms.isEmpty()) {
      term = Z.ONE;
    } else {
      final Z previous = mTerms.get(mTerms.size() - 1);
      term = mSeen.add(previous) ? Functions.SIGMA0.z(previous)
        : previous.add(Functions.SIGMA0.z(mTerms.get(mReference++)));
    }
    mTerms.add(term);
    return term;
  }
}
