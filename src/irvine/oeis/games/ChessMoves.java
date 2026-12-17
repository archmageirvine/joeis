package irvine.oeis.games;

import java.util.TreeSet;

import irvine.oeis.FiniteSequence;

/**
 * Moves on the standard chessboard, numbered one rank at a time.
 * @author Gregory Morse
 */
public class ChessMoves extends FiniteSequence {

  /** Piece types in order of increasing move counts. */
  protected enum Piece { PAWN, KNIGHT, KING, BISHOP, ROOK, QUEEN }

  private static boolean move(final Piece piece, final int from, final int to) {
    final int dx = Math.abs(to % 8 - from % 8);
    final int dy = Math.abs(to / 8 - from / 8);
    if (from == to) {
      return false;
    }
    switch (piece) {
      case PAWN:
        return dy == 1 && dx <= 1 || dy == 2 && dx == 0;
      case KNIGHT:
        return dx * dy == 2;
      case KING:
        return Math.max(dx, dy) == 1;
      case BISHOP:
        return dx == dy;
      case ROOK:
        return dx == 0 || dy == 0;
      default:
        return dx == dy || dx == 0 || dy == 0;
    }
  }

  private static int[] differences(final Piece piece) {
    final TreeSet<Integer> set = new TreeSet<>();
    for (int i = 0; i < 64; ++i) {
      for (int j = 0; j < 64; ++j) {
        if (move(piece, i, j)) {
          set.add(j - i);
        }
      }
    }
    return set.stream().mapToInt(Integer::intValue).toArray();
  }

  private static int count(final Piece piece) {
    // Count moves for White, distinguishing captures by the type of the captured piece.
    int count = piece == Piece.KING ? 2 : 0; // Castling
    for (int i = 0; i < 64; ++i) {
      for (int j = 0; j < 64; ++j) {
        if (!move(piece, i, j)) {
          continue;
        }
        final int rank = j / 8;
        final boolean diagonal = i % 8 != j % 8 && i / 8 != rank;
        final int captures = rank == 0 || rank == 7 ? 4 : 5;
        if (piece == Piece.PAWN) {
          if (i >= 8 && j > i && (rank == i / 8 + 1 || i / 8 == 1)) {
            count += (diagonal ? captures : 1) * (rank == 7 ? 4 : 1);
            if (diagonal && rank == 5) {
              ++count; // En passant
            }
          }
        } else {
          count += 1 + captures;
          // The king cannot have entered check from an unmoved pawn or a cornered bishop.
          if (piece == Piece.KING && diagonal && (rank == 6 && i / 8 == 5 || j == 56 || j == 63)) {
            --count;
          }
        }
      }
    }
    return count;
  }

  private static int[] counts() {
    final int[] result = new int[Piece.values().length];
    for (final Piece piece : Piece.values()) {
      result[piece.ordinal()] = count(piece);
    }
    return result;
  }

  /** Construct the counts by piece. */
  protected ChessMoves() {
    super(1, FINITE, counts());
  }

  /** Construct the differences for a piece. */
  protected ChessMoves(final Piece piece) {
    super(1, FINITE, differences(piece));
  }
}
