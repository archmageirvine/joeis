package irvine.oeis.a087;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087995 Base-10 palindromes that cannot be formed by performing reverse-and-add operations on any previous nonpalindromic positive integers.
 * @author Sean A. Irvine
 */
public class A087995 extends Sequence1 {

  private final HashSet<Long> mSeen = new HashSet<>();
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (Predicates.PALINDROME.is(mN)) {
        if (!mSeen.remove(mN)) {
          return Z.valueOf(mN);
        }
      } else {
        final long v = mN + Functions.REVERSE.l(mN);
        if (Predicates.PALINDROME.is(v)) {
          mSeen.add(v);
        }
      }
    }
  }
}

