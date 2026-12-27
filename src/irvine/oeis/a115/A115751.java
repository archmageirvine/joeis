package irvine.oeis.a115;

import java.util.BitSet;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115751 a(1)=1. a(n) = number of positive divisors of n which are not among the first (n-1) terms of the sequence.
 * @author Gregory Morse
 */
public class A115751 extends Sequence1 {

  private final BitSet mSeen = new BitSet();
  private long mN;

  @Override
  public Z next() {
    final Z result = Integers.SINGLETON.countdiv(++mN, d -> !mSeen.get(d));
    mSeen.set(result.intValueExact());
    return result;
  }
}
