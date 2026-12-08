package irvine.oeis.a402;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A402787 Positions of records in A402487.
 * @author Gregory Morse
 */
public class A402787 extends Sequence1 {

  /** Construct the sequence. */
  public A402787() {
    super();
  }

  private final DirectSequence mLeaves = new A402487();
  private final Deque<Z> mParents = new ArrayDeque<>();
  private Z mEven = null;
  private Z mRecord = Z.ZERO;

  Z recordValue() {
    return mRecord;
  }

  @Override
  public Z next() {
    if (mRecord.isZero()) {
      mRecord = Z.ONE;
      mParents.add(Z.TWO);
      return Z.TWO;
    }
    if (mEven == null) {
      // If p is not a record, both children are bounded by the value at
      // twice an earlier record. Only children of record positions need testing.
      mEven = mParents.removeFirst().multiply2();
      final Z odd = mEven.subtract(1);
      final Z value = mLeaves.a(odd);
      if (value.compareTo(mRecord) > 0) {
        mRecord = value;
        mParents.addLast(odd);
        return odd;
      }
    }
    // The even child doubles its parent's value and beats the odd child.
    final Z even = mEven;
    mEven = null;
    mParents.addLast(even);
    mRecord = mLeaves.a(even);
    return even;
  }
}
