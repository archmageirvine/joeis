package irvine.oeis.a380;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380434 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, the initial digit of n divides a(n) or the initial digit of a(n) divides n.
 * @author Gregory Morse
 */
public class A380434 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private int mN = 0;

  @Override
  public Z next() {
    final int d = Integer.toString(++mN).charAt(0) - '0';
    int k = mLeast;
    while (k % d != 0 && mN % (Integer.toString(k).charAt(0) - '0') != 0) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    return Z.valueOf(k);
  }
}
