package irvine.oeis.a001;

import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005117;

/**
 * A001694 Powerful numbers, definition (1): if a prime p divides n then p^2 must also divide n (also called squareful, square full, square-full or 2-powerful numbers).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001694 extends Sequence1 {

  private static final class Progression implements Comparable<Progression> {
    private final Z mCube;
    private Z mValue;
    private Z mIncrement;

    private Progression(final Z cube) {
      mCube = cube;
      mValue = cube;
      mIncrement = cube.multiply(3);
    }

    private void advance() {
      mValue = mValue.add(mIncrement);
      mIncrement = mIncrement.add(mCube.multiply2());
    }

    @Override
    public int compareTo(final Progression other) {
      return mValue.compareTo(other.mValue);
    }
  }

  private final A005117 mSquarefree = new A005117();
  private final PriorityQueue<Progression> mRows = new PriorityQueue<>();
  private Z mNextCube = mSquarefree.next().pow(3);

  @Override
  public Z next() {
    // Each powerful number is uniquely a^2*b^3 with squarefree b.
    // The next unseen row starts at b^3, so only open it when it wins.
    if (mRows.isEmpty() || mNextCube.compareTo(mRows.peek().mValue) < 0) {
      mRows.add(new Progression(mNextCube));
      mNextCube = mSquarefree.next().pow(3);
    }
    final Progression row = mRows.remove();
    final Z result = row.mValue;
    row.advance();
    mRows.add(row);
    return result;
  }
}
