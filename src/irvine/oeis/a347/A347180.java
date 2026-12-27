package irvine.oeis.a347;

import java.util.BitSet;
import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A347180 Lexicographically earliest sequence of distinct positive integers such that the first digit of a(n) is visible in a(n) * a(n+1).
 * @author Gregory Morse
 */
public class A347180 extends Sequence1 {

  private final BinaryOperator<Z> mOp;
  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private Z mPrev;

  protected A347180(final BinaryOperator<Z> op) {
    mOp = op;
  }

  @Override
  public Z next() {
    int k = mLeast;
    if (mPrev != null) {
      final char first = mPrev.toString().charAt(0);
      while (mOp.apply(mPrev, Z.valueOf(k)).toString().indexOf(first) < 0) {
        k = mUsed.nextClearBit(k + 1);
      }
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mPrev = Z.valueOf(k);
    return mPrev;
  }

  /** Construct the sequence. */
  public A347180() {
    this(Z::multiply);
  }
}
