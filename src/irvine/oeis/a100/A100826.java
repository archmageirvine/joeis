package irvine.oeis.a100;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100826 a(1) = 1; a(n+1) = gcd(n,a(n))-th smallest positive integer not already in the sequence.
 * @author Gregory Morse
 */
public class A100826 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN = 0;
  private int mLast = 1;

  @Override
  public Z next() {
    int k = 0;
    for (int j = Functions.GCD.i(mN, mLast); j > 0; --j) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLast = k;
    ++mN;
    return Z.valueOf(k);
  }
}
