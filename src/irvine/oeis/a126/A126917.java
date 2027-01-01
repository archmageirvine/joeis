package irvine.oeis.a126;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A126917 a(1)=1. a(n) = the (largest proper divisor of n)th integer from among those positive integers not occurring earlier in the sequence.
 * @author Gregory Morse
 */
public class A126917 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN;

  @Override
  public Z next() {
    ++mN;
    final int rank = mN == 1 ? 1 : mN / Functions.LPF.i(mN);
    int k = 0;
    for (int j = 0; j < rank; ++j) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    return Z.valueOf(k);
  }
}
