package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Greedy coprime labels on one or four square spiral arms.
 * @author Gregory Morse
 */
public class CoprimeSpiral extends Sequence1 {

  /** Select the scope in which labels cannot repeat. */
  protected enum Distinct {
    /** Labels may repeat. */
    NONE,
    /** Each arm has distinct labels. */
    ARM,
    /** Every label on the board is distinct. */
    GLOBAL
  }

  private static final long[][] MOVES = {{1, 0}, {0, -1}, {-1, 0}, {0, 1}};
  private static final Z WHEEL_MODULUS = Z.valueOf(210);
  private final Map<Pair<Long, Long>, Z> mBoard = new HashMap<>();
  private final Used[] mUsed;
  private final boolean mDiagonal;
  private final boolean mFour;
  private final int mSelect;
  private final int[] mSeeds;
  private int mNextSeed = 0;
  private int mArm = 0;
  private long mX = 0;
  private long mY = 0;
  private int mDirection = 0;
  private long mSide = 1;
  private long mRemaining = 1;

  // Follow links from used labels to the next possible label. Compressing
  // a chain skips an entire run of already assigned integers.
  private static final class Wheel {
    private final int mModulus;
    private final int[] mOffsets;
    private final Map<Z, Z> mNext = new HashMap<>();

    private Wheel(final int modulus) {
      mModulus = modulus;
      mOffsets = new int[modulus];
      for (int r = 0; r < modulus; ++r) {
        int j = 0;
        while (Functions.GCD.i(r + j, modulus) != 1) {
          ++j;
        }
        mOffsets[r] = j;
      }
    }

    private Z available(final Z lower) {
      Z next;
      final Z start = lower.add(mOffsets[(int) lower.mod(mModulus)]);
      Z root = start;
      while ((next = mNext.get(root)) != null) {
        root = next;
      }
      Z value = start;
      while ((next = mNext.get(value)) != null && !next.equals(root)) {
        mNext.put(value, root);
        value = next;
      }
      return root;
    }

    private void add(final Z value) {
      if (mOffsets[(int) value.mod(mModulus)] == 0) {
        mNext.put(value, available(value.add(1)));
      }
    }
  }

  private static final class Used {
    private final Set<Z> mValues = new HashSet<>();
    private final Map<Integer, Wheel> mWheels = new HashMap<>();

    private Wheel wheel(final int modulus) {
      return mWheels.computeIfAbsent(modulus, d -> {
        final Wheel wheel = new Wheel(d);
        for (final Z value : mValues) {
          wheel.add(value);
        }
        return wheel;
      });
    }

    private void add(final Z value) {
      mValues.add(value);
      for (final Wheel wheel : mWheels.values()) {
        wheel.add(value);
      }
    }
  }

  /**
   * Construct the globally distinct one-arm spiral with center label 1.
   * @param diagonal count the eight neighbors instead of only the four orthogonal neighbors
   */
  protected CoprimeSpiral(final boolean diagonal) {
    this(diagonal, Distinct.GLOBAL, false, -1);
  }

  /**
   * Construct a spiral with four arms around a central square.
   * @param diagonal count the eight neighbors instead of only the four orthogonal neighbors
   * @param distinct policy for repeated labels
   * @param select arm 0 to 3, or -1 to emit the whole board in visiting order
   */
  protected CoprimeSpiral(final boolean diagonal, final Distinct distinct, final int select) {
    this(diagonal, distinct, true, select);
  }

  private CoprimeSpiral(final boolean diagonal, final Distinct distinct, final boolean four, final int select) {
    mDiagonal = diagonal;
    mFour = four;
    mSelect = select;
    mSeeds = four ? (diagonal ? new int[] {2, 3, 5, 7} : new int[] {2, 3, 4, 5}) : new int[] {1};
    mUsed = new Used[mSeeds.length];
    long x = 0;
    long y = 0;
    for (int j = 0; j < mSeeds.length; ++j) {
      if (distinct != Distinct.NONE) {
        mUsed[j] = distinct == Distinct.GLOBAL && j != 0 ? mUsed[0] : new Used();
      }
      place(j, x, y, Z.valueOf(mSeeds[j]));
      final long t = x;
      x = y;
      y = -1 - t;
    }
  }

  private void place(final int arm, final long x, final long y, final Z label) {
    mBoard.put(new Pair<>(x, y), label);
    if (mUsed[arm] != null) {
      mUsed[arm].add(label);
    }
  }

  private Z candidate(final long x, final long y) {
    Z product = Z.ONE;
    for (int dx = -1; dx <= 1; ++dx) {
      for (int dy = -1; dy <= 1; ++dy) {
        if ((dx != 0 || dy != 0) && (mDiagonal || dx == 0 || dy == 0)) {
          final Z v = mBoard.get(new Pair<>(x + dx, y + dy));
          if (v != null) {
            product = product.multiply(v);
          }
        }
      }
    }
    final Used used = mUsed[mArm];
    // Keep disjoint successor chains for the small-prime restrictions
    // that actually occur. Every candidate still has its exact gcd tested.
    final Wheel wheel = used == null ? null : used.wheel(product.gcd(WHEEL_MODULUS).intValue());
    Z label = wheel == null ? Z.TWO : wheel.available(Z.TWO);
    while (!label.gcd(product).equals(Z.ONE)) {
      label = label.add(1);
      if (wheel != null) {
        label = wheel.available(label);
      }
    }
    return label;
  }

  private void move() {
    mX += MOVES[mDirection][0];
    mY += MOVES[mDirection][1];
    if (--mRemaining == 0) {
      mDirection = (mDirection + 1) & 3;
      // The four-arm path winds around a square center, with side
      // lengths 1,3,5,...; the one-arm path uses 1,1,2,2,....
      mSide += mFour ? 2 : (mDirection & 1) == 0 ? 1 : 0;
      mRemaining = mSide;
    }
  }

  private int nextArm() {
    return mNextSeed < mSeeds.length ? mNextSeed : mArm;
  }

  private Z visit() {
    if (mNextSeed < mSeeds.length) {
      return Z.valueOf(mSeeds[mNextSeed++]);
    }
    if (mArm == 0) {
      move();
    }
    long x = mX;
    long y = mY;
    // Rotate clockwise about (-1/2,-1/2) for the other three arms.
    for (int j = 0; j < mArm; ++j) {
      final long t = x;
      x = y;
      y = -1 - t;
    }
    final Z label = candidate(x, y);
    place(mArm, x, y, label);
    mArm = (mArm + 1) % mSeeds.length;
    return label;
  }

  @Override
  public Z next() {
    if (mSelect >= 0) {
      while (nextArm() != mSelect) {
        visit();
      }
    }
    return visit();
  }
}
