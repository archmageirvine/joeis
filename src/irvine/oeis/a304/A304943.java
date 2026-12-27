package irvine.oeis.a304;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000073;
import irvine.oeis.a005.A005117;

/**
 * A304943 Number of ways to write n as the sum of a positive tribonacci number (A000073) and a positive odd squarefree number.
 * @author Gregory Morse
 */
public class A304943 extends Sequence1 {

  private final Sequence mTribonacci = new A000073().skip(3);
  private final A005117 mSquarefree = new A005117();
  private final List<Integer> mSmall = new ArrayList<>();
  private final BitSet mOddSquarefree = new BitSet();
  private Z mNextTri = mTribonacci.next();
  private Z mNextSqf = mSquarefree.next();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    while (mNextTri.compareTo(mN) < 0) {
      mSmall.add(mNextTri.intValueExact());
      mNextTri = mTribonacci.next();
    }
    while (mNextSqf.compareTo(mN) < 0) {
      if (mNextSqf.isOdd()) {
        mOddSquarefree.set(mNextSqf.intValueExact());
      }
      mNextSqf = mSquarefree.next();
    }
    int count = 0;
    for (final int t : mSmall) {
      if (mOddSquarefree.get(mN - t)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
