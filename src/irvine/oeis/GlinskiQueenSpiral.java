package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.HexSpiral;
import irvine.math.z.Z;

/**
 * Greedy placement of Glinski queens on a hexagonal spiral.
 * @author Gregory Morse
 */
public class GlinskiQueenSpiral extends Sequence0 {

  private static final int LINES = 6;
  private final HexSpiral[] mSpirals;
  private final long[] mPositions;
  private final HashSet<Long> mOccupied = new HashSet<>();
  private final ArrayList<ArrayList<HashSet<Integer>>> mLines = new ArrayList<>();
  private final int mTarget;

  /**
   * Construct a placement sequence for one of the players.
   * @param players number of players
   * @param target selected player, starting at zero
   */
  protected GlinskiQueenSpiral(final int players, final int target) {
    mTarget = target;
    mSpirals = new HexSpiral[players];
    mPositions = new long[players];
    for (int k = 0; k < players; ++k) {
      mSpirals[k] = new HexSpiral();
      mPositions[k] = -1;
      final ArrayList<HashSet<Integer>> lines = new ArrayList<>(LINES);
      for (int j = 0; j < LINES; ++j) {
        lines.add(new HashSet<>());
      }
      mLines.add(lines);
    }
  }

  /**
   * Return the six queen-line coordinates through this hexagonal cell.
   * @param point encoded hexagonal cell
   * @return line coordinates
   */
  public static int[] lines(final long point) {
    final int q = HexSpiral.q(point);
    final int r = HexSpiral.r(point);
    return new int[] {q, r, q + r, q - r, 2 * q + r, q + 2 * r};
  }

  private boolean safe(final int[] lines, final int player) {
    for (int c = 0; c < mSpirals.length; ++c) {
      if (c != player || mSpirals.length == 1) {
        for (int j = 0; j < LINES; ++j) {
          if (mLines.get(c).get(j).contains(lines[j])) {
            return false;
          }
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    for (int c = 0; c < mSpirals.length; ++c) {
      // Occupied and attacked cells remain unavailable, so each player scans only once.
      while (true) {
        ++mPositions[c];
        final long point = mSpirals[c].next();
        if (!mOccupied.contains(point)) {
          final int[] lines = lines(point);
          if (safe(lines, c)) {
            mOccupied.add(point);
            for (int j = 0; j < LINES; ++j) {
              mLines.get(c).get(j).add(lines[j]);
            }
            break;
          }
        }
      }
    }
    return Z.valueOf(mPositions[mTarget]);
  }
}
