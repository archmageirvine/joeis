package irvine.oeis.a337;

import java.util.HashMap;
import java.util.Map;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a336.A336957;

/**
 * A337066 a(n) is the smallest k such that A336957(k) = n, or -1 if n does not appear in A336957.
 * @author Gregory Morse
 */
public class A337066 extends Sequence1 implements DirectSequence {

  private final Sequence mA = new A336957();
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mPosition = Z.ZERO;
  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    // Nichols, arXiv:2609.18054v5, Theorem 1.1: the range is 1, 2,
    // and the integers with at least two distinct prime divisors.
    if (n.compareTo(Z.TWO) > 0 && Predicates.PRIME_POWER.is(n)) {
      return Z.NEG_ONE;
    }
    while (!mPositions.containsKey(n)) {
      mPosition = mPosition.add(1);
      mPositions.put(mA.next(), mPosition);
    }
    return mPositions.get(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
