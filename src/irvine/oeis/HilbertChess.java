package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.Lattice;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.util.array.LongDynamicLongArray;

/**
 * Greedy chess piece placements on cells ordered by the Hilbert curve.
 * @author Gregory Morse
 */
public final class HilbertChess {

  private static final class Player {
    private final Sequence mX = new A059252();
    private final Sequence mY = new A059253();
    private final Set<Long> mPieces = new HashSet<>();
    private long mIndex = 0;
  }

  private final Lattice mMoves;
  private final Player[] mPlayers;
  private final LongDynamicLongArray mTurns = new LongDynamicLongArray();
  private long mTurn = 0;
  private int mSide = 0;

  /**
   * Construct the greedy placement process.
   * @param moves allowed moves of a piece
   * @param alternating true for two players, false for one player avoiding its own pieces
   */
  public HilbertChess(final Lattice moves, final boolean alternating) {
    mMoves = moves;
    mPlayers = alternating ? new Player[] {new Player(), new Player()} : new Player[] {new Player()};
  }

  private boolean available(final long point, final Player player, final Player opponent) {
    if (player.mPieces.contains(point) || opponent.mPieces.contains(point)) {
      return false;
    }
    for (int k = 0; k < mMoves.neighbourCount(point); ++k) {
      if (opponent.mPieces.contains(mMoves.neighbour(point, k))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Make the next placement.
   * @return the index of the occupied cell
   */
  public long play() {
    final Player player = mPlayers[mSide];
    final int otherSide = mPlayers.length == 1 ? 0 : 1 - mSide;
    final Player opponent = mPlayers[otherSide];
    while (true) {
      final long index = player.mIndex++;
      final long point = mMoves.toPoint(player.mX.next().longValueExact(), player.mY.next().longValueExact());
      if (available(point, player, opponent)) {
        player.mPieces.add(point);
        mTurns.set(index, ++mTurn);
        mSide = otherSide;
        return index;
      }
    }
  }

  /**
   * Return the turn of a cell, or zero if it is never occupied.
   * @param index index of the cell
   * @return the turn, starting at one
   */
  public long turnAt(final long index) {
    for (final Player player : mPlayers) {
      // Occupation and attacks persist, so a player never returns to a rejected cell.
      while (player.mIndex <= index) {
        play();
      }
    }
    return mTurns.get(index);
  }
}
