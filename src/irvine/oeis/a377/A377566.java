package irvine.oeis.a377;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A377566 Lexicographically earliest infinite sequence of distinct positive integers such that if j = a(n-1) is primorial, a(n) is the smallest prime not already a term, whereas if j is not primorial a(n) is the smallest novel number &gt; j divisible by rad(j).
 * @author Gregory Morse
 */
public class A377566 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mLast = Z.ONE;
  private Z mPrime = Z.ONE;

  @Override
  public Z next() {
    if (mUsed.isEmpty()) {
      mUsed.add(mLast);
    } else if (Predicates.PRIMORIAL.is(mLast)) {
      do {
        mPrime = Functions.NEXT_PRIME.z(mPrime);
      } while (!mUsed.add(mPrime));
      mLast = mPrime;
    } else {
      final Z rad = Functions.RAD.z(mLast);
      do {
        mLast = mLast.add(rad);
      } while (!mUsed.add(mLast));
    }
    return mLast;
  }
}
