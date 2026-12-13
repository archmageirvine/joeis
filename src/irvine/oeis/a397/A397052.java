package irvine.oeis.a397;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.HilbertChess;
import irvine.oeis.Sequence1;

/**
 * A397052 Consider the Hilbert curve with its cells numbered starting at 0. Two players take turns and place knights at the smallest unoccupied cell not attacked by an existing knight of the other player. Sequence lists cells occupied by the first player.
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
