package irvine.oeis.a107;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A107946 Start with S(0)={1}, then S(k+1) equals the concatenation of S(k) with the partial sums of S(k); the limit gives this sequence.
 * @author Gregory Morse
 */
public class A107946 extends Sequence1 {

  private final ArrayList<Z> mSums = new ArrayList<>();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final int n = mSums.size();
    final Z t = n == 0 ? Z.ONE : mSums.get(n - Integer.highestOneBit(n));
    mSum = mSum.add(t);
    mSums.add(mSum);
    return t;
  }
}
