package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Trident growth on a triangular lattice.
 * @author Gregory Morse
 */
public class EToothpickSequence extends Sequence0 {

  /** Initial configuration and contact rule. */
  protected enum Mode {
    SINGLE, SNOWFLAKE, NO_PARALLEL
  }

  private static final int[] DX = {1, 0, -1, -1, 0, 1};
  private static final int[] DY = {0, 1, 1, 0, -1, -1};

  private static final class Trident {
    private final int mX;
    private final int mY;
    private final int mDirection;

    private Trident(final int x, final int y, final int direction) {
      mX = x;
      mY = y;
      mDirection = direction;
    }

    private Trident extend(final int dir) {
      return new Trident(mX + DX[dir], mY + DY[dir], dir);
    }
  }

  private final ToothpickLattice mTouched = new ToothpickLattice();
  private final ToothpickLattice mJoined = new ToothpickLattice();
  private final Mode mMode;
  private List<Trident> mFront;
  private long mTotal = 0;
  private boolean mStarted = false;

  /**
   * Construct the trident automaton.
   * @param mode initial configuration and contact rule
   */
  protected EToothpickSequence(final Mode mode) {
    mMode = mode;
    final Trident seed = new Trident(0, 0, 0);
    mFront = mode == Mode.SINGLE ? List.of(seed) : List.of(seed, new Trident(0, 0, 3));
  }

  private boolean canExtend(final Trident t) {
    if (mJoined.contains(t.mX, t.mY)) {
      return false;
    }
    for (int k = 5; k <= 7; ++k) {
      final int d = (t.mDirection + k) % 6;
      if (mTouched.contains(t.mX + DX[d], t.mY + DY[d])) {
        return false;
      }
    }
    return true;
  }

  private static void removeParallelContacts(final List<Trident> next) {
    final ToothpickLattice[] proposed = {
      new ToothpickLattice(), new ToothpickLattice(), new ToothpickLattice()
    };
    final ToothpickLattice[] contested = {
      new ToothpickLattice(), new ToothpickLattice(), new ToothpickLattice()
    };
    // Both proposed tridents are rejected when their legs meet on the
    // same axis. Opposite directions have the same index modulo three.
    for (final Trident t : next) {
      for (int k = 5; k <= 7; ++k) {
        final int d = (t.mDirection + k) % 6;
        final int x = t.mX + DX[d];
        final int y = t.mY + DY[d];
        if (!proposed[d % 3].add(x, y)) {
          contested[d % 3].add(x, y);
        }
      }
    }
    next.removeIf(t -> {
      for (int k = 5; k <= 7; ++k) {
        final int d = (t.mDirection + k) % 6;
        if (contested[d % 3].contains(t.mX + DX[d], t.mY + DY[d])) {
          return true;
        }
      }
      return false;
    });
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      return Z.ZERO;
    }
    mTotal += mFront.size();
    final List<Trident> tips = new ArrayList<>();
    for (final Trident t : mFront) {
      for (int k = 5; k <= 7; ++k) {
        final Trident p = t.extend((t.mDirection + k) % 6);
        if (!mTouched.add(p.mX, p.mY)) {
          mJoined.add(p.mX, p.mY);
        }
        tips.add(p);
      }
    }
    tips.removeIf(t -> !canExtend(t));
    if (mMode == Mode.NO_PARALLEL) {
      removeParallelContacts(tips);
    }
    mFront = tips;
    return Z.valueOf(mTotal);
  }
}
