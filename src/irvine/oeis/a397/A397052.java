package irvine.oeis.a397;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.HilbertChess;
import irvine.oeis.Sequence1;

/**
 * A397052
 * @author Gregory Morse
 */
public class A397052 extends Sequence1 {

  private final HilbertChess mChess = new HilbertChess(Lattices.KNIGHT, true);
  private final boolean mSecond;

  /** Construct the sequence. */
  public A397052() {
    this(false);
  }

  /**
   * Choose the stream of moves.
   * @param second whether to return the second player's moves
   */
  protected A397052(final boolean second) {
    mSecond = second;
  }

  @Override
  public Z next() {
    final long first = mChess.play();
    final long second = mChess.play();
    return Z.valueOf(mSecond ? second : first);
  }
}
