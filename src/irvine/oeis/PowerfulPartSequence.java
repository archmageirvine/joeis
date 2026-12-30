package irvine.oeis;

import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.a005.A005117;
import irvine.oeis.memory.MemorySequence;

/**
 * Numbers whose powerful part belongs to a given sequence.
 * @author Gregory Morse
 */
public class PowerfulPartSequence extends AbstractSequence {

  private static final class Progression implements Comparable<Progression> {
    private final Z mCore;
    private int mIndex = 0;
    private Z mValue;

    private Progression(final Z core) {
      mCore = core;
      mValue = core;
    }

    @Override
    public int compareTo(final Progression other) {
      return mValue.compareTo(other.mValue);
    }
  }

  private final Sequence mCores;
  private final MemorySequence mSquarefree = MemorySequence.cachedSequence(new A005117());
  private final PriorityQueue<Progression> mRows = new PriorityQueue<>();
  private Z mCore;

  /**
   * Construct the expansion.
   * @param offset sequence offset
   * @param cores increasing infinite sequence of powerful numbers
   */
  protected PowerfulPartSequence(final int offset, final Sequence cores) {
    super(offset);
    mCores = cores;
    mCore = mCores.next();
  }

  @Override
  public Z next() {
    // The powerful part is unique. Open an unseen row only when its
    // least possible value can precede the current minimum.
    while (mRows.isEmpty() || mCore.compareTo(mRows.peek().mValue) <= 0) {
      mRows.add(new Progression(mCore));
      mCore = mCores.next();
    }
    final Progression row = mRows.remove();
    final Z value = row.mValue;
    Z cofactor;
    do {
      cofactor = mSquarefree.a(++row.mIndex);
    } while (!cofactor.gcd(row.mCore).isOne());
    row.mValue = cofactor.multiply(row.mCore);
    mRows.add(row);
    return value;
  }
}
