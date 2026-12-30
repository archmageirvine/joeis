package irvine.oeis.a166;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A166109 a(1)=5. For n &gt;= 2, a(n) = the smallest prime p &gt; a(n-1) where neither p+1 nor p-1 is divisible by any (earlier) term of this sequence.
 * @author Gregory Morse
 */
public class A166109 extends Sequence1 {

  private final HashSet<Long> mSeen = new HashSet<>();
  private long mP = 3;

  private boolean permitted(final long n) {
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (mSeen.contains(p.longValue())) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      mP = Functions.NEXT_PRIME.l(mP);
    } while (!permitted(mP - 1) || !permitted(mP + 1));
    mSeen.add(mP);
    return Z.valueOf(mP);
  }
}
