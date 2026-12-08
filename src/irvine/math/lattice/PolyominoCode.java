package irvine.math.lattice;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Antidiagonal binary encoding of square-lattice animals.
 * @author Gregory Morse
 */
public final class PolyominoCode {

  private static final Lattice LATTICE = Lattices.Z2;

  private PolyominoCode() {
  }

  private static int bit(final long x, final long y) {
    final long diagonal = x + y;
    return Math.toIntExact(diagonal * (diagonal + 1) / 2 + x);
  }

  /**
   * Return the bit position of a point in the nonnegative quadrant.
   * @param point lattice point
   * @return antidiagonal index
   */
  public static int index(final long point) {
    return bit(LATTICE.ordinate(point, 0), LATTICE.ordinate(point, 1));
  }

  /**
   * Recover the cells of an animal from its antidiagonal code.
   * @param code binary encoding
   * @return the encoded animal
   */
  public static Animal decode(final Z code) {
    final long[] points = new long[code.bitCount()];
    int diagonal = 0;
    long base = 0;
    int k = 0;
    for (Z cells = code; !cells.isZero();) {
      final int index = cells.getLowestSetBit();
      while (base + diagonal < index) {
        base += ++diagonal;
      }
      final long x = index - base;
      points[k++] = LATTICE.toPoint(x, diagonal - x);
      cells = cells.clearBit(index);
    }
    return new Animal(points);
  }

  private static final class Frame {
    private final long[] mX;
    private final long[] mY;
    private final boolean mCorner;
    private long mMinX = Long.MAX_VALUE;
    private long mMaxX = Long.MIN_VALUE;
    private long mMinY = Long.MAX_VALUE;
    private long mMaxY = Long.MIN_VALUE;

    private Frame(final Animal animal, final boolean corner) {
      mCorner = corner;
      mX = new long[animal.size()];
      mY = new long[mX.length];
      int k = 0;
      for (final long p : animal.points()) {
        final long x = LATTICE.ordinate(p, 0);
        final long y = LATTICE.ordinate(p, 1);
        final long u = corner ? x + y : x;
        final long v = corner ? x - y : y;
        mX[k] = u;
        mY[k++] = v;
        mMinX = Math.min(mMinX, u);
        mMaxX = Math.max(mMaxX, u);
        mMinY = Math.min(mMinY, v);
        mMaxY = Math.max(mMaxY, v);
      }
    }

    private int index(final long u, final long v, final int pose) {
      final long x = (pose & 1) == 0 ? u - mMinX : mMaxX - u;
      final long y = (pose & 2) == 0 ? v - mMinY : mMaxY - v;
      return (pose & 4) == 0 ? bit(x, y) : bit(y, x);
    }

    private Z code(final int pose) {
      Z value = Z.ZERO;
      for (int k = 0; k < mX.length; ++k) {
        value = value.setBit(index(mX[k], mY[k], pose));
      }
      return value;
    }
  }

  /**
   * A minimum encoding together with the coordinate change producing it.
   */
  public static final class Form {
    private final Frame mFrame;
    private final int mPose;
    private final Z mCode;

    private Form(final Frame frame, final int pose, final Z code) {
      mFrame = frame;
      mPose = pose;
      mCode = code;
    }

    /**
     * Return the canonical code.
     * @return minimal binary code
     */
    public Z code() {
      return mCode;
    }

    /**
     * Transport a distinguished point through the normalization.
     * @param p lattice point in the original animal
     * @return bit position in the canonical code
     */
    public int index(final long p) {
      final long x = LATTICE.ordinate(p, 0);
      final long y = LATTICE.ordinate(p, 1);
      return mFrame.index(mFrame.mCorner ? x + y : x, mFrame.mCorner ? x - y : y, mPose);
    }
  }

  /**
   * Compute the minimum binary code over rotations, reflections, and translations.
   * @param animal the animal
   * @param corner use diagonal connectivity coordinates
   * @return canonical transformation
   */
  public static Form canonical(final Animal animal, final boolean corner) {
    final Frame frame = new Frame(animal, corner);
    int pose = 0;
    Z minimum = frame.code(0);
    for (int k = 1; k < 8; ++k) {
      final Z value = frame.code(k);
      if (value.compareTo(minimum) < 0) {
        minimum = value;
        pose = k;
      }
    }
    return new Form(frame, pose, minimum);
  }

  /**
   * Enumerate all fixed codes in the dihedral orbit of an animal.
   * @param animal the animal
   * @return distinct binary codes
   */
  public static Set<Z> orientations(final Animal animal) {
    final Frame frame = new Frame(animal, false);
    final Set<Z> codes = new HashSet<>();
    for (int k = 0; k < 8; ++k) {
      codes.add(frame.code(k));
    }
    return codes;
  }

  /**
   * Compute the code after translating to both axes but without rotating or reflecting.
   * @param animal the animal
   * @return fixed binary code
   */
  public static Z fixed(final Animal animal) {
    return new Frame(animal, false).code(0);
  }

  /**
   * List translation or dihedral representatives obtained by adding one cell.
   * @param animal parent animal
   * @param lattice square lattice with the desired connectivity
   * @param free true to identify dihedral images
   * @return child shapes
   */
  public static Set<Animal> children(final Animal animal, final Lattice lattice, final boolean free) {
    final Set<Animal> result = new HashSet<>();
    for (final long p : animal.perimeter(lattice).points()) {
      if (!animal.contains(p)) {
        final Animal child = new Animal(animal, p);
        result.add(free ? Canons.freeCanon(child) : Canons.translate(lattice, child));
      }
    }
    return result;
  }

  /**
   * Multiply the point-mass moment of inertia by the size of an animal.
   * @param animal the animal
   * @return sum of squared distances over unordered pairs
   */
  public static Z inertia(final Animal animal) {
    Z x = Z.ZERO;
    Z y = Z.ZERO;
    Z squares = Z.ZERO;
    for (final long p : animal.points()) {
      final Z u = Z.valueOf(LATTICE.ordinate(p, 0));
      final Z v = Z.valueOf(LATTICE.ordinate(p, 1));
      x = x.add(u);
      y = y.add(v);
      squares = squares.add(u.square()).add(v.square());
    }
    return squares.multiply(animal.size()).subtract(x.square()).subtract(y.square());
  }
}
