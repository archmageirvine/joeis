package irvine.oeis.a384;

import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005117;

/**
 * A384517 Nonsquarefree numbers that are squarefree numbers raised to an even power.
 * @author Gregory Morse
 */
public class A384517 extends Sequence1 {

  private final TreeMap<Z, Z> mPowers = new TreeMap<>();
  private final A005117 mSquarefree = new A005117();
  private final int mExponent;
  private Z mBase;
  private Z mNext;

  /**
   * Construct the sequence for a specified initial exponent.
   * @param exponent first exponent
   */
  protected A384517(final int exponent) {
    mExponent = exponent;
  }

  /** Construct the sequence. */
  public A384517() {
    this(2);
  }

  @Override
  public Z next() {
    if (mNext == null) {
      mSquarefree.next();
      mBase = mSquarefree.next();
      mNext = mBase.pow(mExponent);
    }
    // Distinct squarefree bases greater than one cannot have a common power.
    if (mPowers.isEmpty() || mNext.compareTo(mPowers.firstKey()) < 0) {
      mPowers.put(mNext, mBase.square());
      mBase = mSquarefree.next();
      mNext = mBase.pow(mExponent);
    }
    final Z res = mPowers.firstKey();
    final Z step = mPowers.remove(res);
    mPowers.put(res.multiply(step), step);
    return res;
  }
}
