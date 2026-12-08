package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Polygon dissections into equal-sized cells, or polyominoes in the regular
 * tiling with tree dual. The cell-rooted counts use the cycle indices of
 * rotations and reflections; dissymmetry gives the unrooted counts.
 * @author Gregory Morse
 */
public class PolygonDissectionSequence extends AbstractSequence {

  /** Symmetry and rooting conventions. */
  public enum Mode {
    /** Up to rotation. */
    ORIENTED,
    /** Up to rotation and reflection. */
    FREE,
    /** Achiral classes. */
    ACHIRAL,
    /** Mirror-image pairs of chiral classes. */
    CHIRAL,
    /** Mirror-image pairs with trivial stabilizer. */
    ASYMMETRIC,
    /** Cell-rooted, up to rotation. */
    ROOTED_ORIENTED,
    /** Cell-rooted, up to rotation and reflection. */
    ROOTED_FREE,
    /** Cell-rooted achiral classes. */
    ROOTED_ACHIRAL
  }

  private final int mSides;
  private final Mode mMode;
  private long mN;

  /**
   * Construct the sequence.
   * @param offset first size
   * @param sides number of sides per cell
   * @param mode counting convention
   */
  protected PolygonDissectionSequence(final int offset, final int sides, final Mode mode) {
    super(offset);
    mSides = sides;
    mMode = mode;
    mN = offset - 1L;
  }

  // The coefficient of G(x)^power, where G = 1 + x G^(sides-1).
  static Z power(final int sides, final long n, final int power) {
    if (n < 0) {
      return Z.ZERO;
    }
    if (n == 0) {
      return Z.ONE;
    }
    final long top = (sides - 1L) * n + power;
    return power == 0 ? Z.ZERO : Binomial.binomial(top, n).multiply(power).divide(top);
  }

  private static Z even(final int sides, final long n, final int power) {
    return (n & 1) == 0 ? power(sides, n / 2, power) : Z.ZERO;
  }

  static Z cyclic(final int sides, final int slots, final long n, final int branches) {
    final int[] multiplicities = new int[slots + 1];
    final Z size = Z.valueOf(slots);
    for (int shift = 0; shift < slots; ++shift) {
      ++multiplicities[slots / size.gcd(shift).intValueExact()];
    }
    Z total = Z.ZERO;
    for (int d = 1; d <= slots; ++d) {
      if (multiplicities[d] != 0 && n % d == 0) {
        total = total.add(power(sides, n / d, branches * (slots / d)).multiply(multiplicities[d]));
      }
    }
    return total.divide(slots);
  }

  // For E=G(x^2), the series M of mirror-invariant optional planted
  // branches is 1+xE^((sides-1)/2) for odd sides, E+xE^(sides/2) otherwise.
  private static Z mirror(final int sides, final long n, final int pairs) {
    return even(sides, n, pairs + 1 - (sides & 1)).add(even(sides, n - 1, pairs + sides / 2));
  }

  private static Z mirrorSquare(final int sides, final long n, final int pairs) {
    final int e = 1 - (sides & 1);
    final int o = sides / 2;
    return even(sides, n, pairs + 2 * e).add(even(sides, n - 1, pairs + e + o).multiply2())
      .add(even(sides, n - 2, pairs + 2 * o));
  }

  static Z reflection(final int sides, final int slots, final long n, final int branches) {
    // A reflection either swaps two slots with their ordered branch lists,
    // or reverses the branch list in a fixed slot.
    return (slots & 1) != 0 ? involution(sides, n, slots / 2, 1, branches)
      : involution(sides, n, slots / 2 - 1, 2, branches)
        .add(involution(sides, n, slots / 2, 0, branches)).divide2();
  }

  static Z involution(final int sides, final long n, final int pairs, final int fixed, final int branches) {
    final int pairedBranches = pairs * branches + fixed * (branches / 2);
    if ((branches & 1) == 0 || fixed == 0) {
      return even(sides, n, pairedBranches);
    }
    return fixed == 1 ? mirror(sides, n, pairedBranches) : mirrorSquare(sides, n, pairedBranches);
  }

  private static Z periodicChiral(final int sides, final int slots, final long weight) {
    Z total = Z.ZERO;
    for (int d = 2; d <= slots; ++d) {
      if (slots % d == 0 && weight % d == 0) {
        final int period = slots / d;
        final long size = weight / d;
        final Z pairs = cyclic(sides, period, size, 1).subtract(reflection(sides, period, size, 1)).divide2();
        total = total.add(pairs.subtract(periodicChiral(sides, period, size)));
      }
    }
    return total;
  }

  private static Z rotationalChiralPairs(final int sides, final long n, final Z edgePairs) {
    // A nonidentity rotation fixes the central cell or reverses the central
    // edge. At a cell, count each repeated word by its primitive block.
    final Z edge = (n & 1) == 0 ? edgePairs.subtract(mirror(sides, n / 2, 0)).divide2() : Z.ZERO;
    return edge.add(periodicChiral(sides, sides, n - 1));
  }

  /**
   * Count dissections for the specified parameters.
   * @param sides number of sides per cell
   * @param n number of cells
   * @param mode counting convention
   * @return count of dissections
   */
  public static Z count(final int sides, final long n, final Mode mode) {
    if (n == 0) {
      return mode == Mode.CHIRAL || mode == Mode.ASYMMETRIC ? Z.ZERO : Z.ONE;
    }
    final Z vertex = cyclic(sides, sides, n - 1, 1);
    final Z vertexAchiral = reflection(sides, sides, n - 1, 1);
    switch (mode) {
      case ROOTED_ORIENTED:
        return vertex;
      case ROOTED_FREE:
        return vertex.add(vertexAchiral).divide2();
      case ROOTED_ACHIRAL:
        return vertexAchiral;
      default:
        final Z edgePairs = even(sides, n, 1);
        // G-1 and M-1 are the nonempty branches. Since n>0 their squares
        // have coefficients [x^n](G^2-2G) and [x^n](M^2-2M).
        final Z branchPairs = power(sides, n, 2).subtract(power(sides, n, 1).multiply2());
        final Z mirrorPairs = mirrorSquare(sides, n, 0).subtract(mirror(sides, n, 0).multiply2());
        final Z oriented = vertex.subtract(branchPairs.subtract(edgePairs).divide2());
        final Z achiral = vertexAchiral.add(edgePairs.subtract(mirrorPairs).divide2());
        switch (mode) {
          case ORIENTED:
            return oriented;
          case FREE:
            return oriented.add(achiral).divide2();
          case ACHIRAL:
            return achiral;
          case CHIRAL:
            return oriented.subtract(achiral).divide2();
          default:
            return oriented.subtract(achiral).divide2().subtract(rotationalChiralPairs(sides, n, edgePairs));
        }
    }
  }

  @Override
  public Z next() {
    return count(mSides, ++mN, mMode);
  }
}
