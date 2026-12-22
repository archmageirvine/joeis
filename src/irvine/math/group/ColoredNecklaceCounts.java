package irvine.math.group;

import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Counts cyclic words over a fixed palette, with rotation and reflection symmetries.
 * @author Gregory Morse
 */
public final class ColoredNecklaceCounts {

  private ColoredNecklaceCounts() {
  }

  /**
   * Count necklaces equivalent to their mirror image.
   * @param n number of beads
   * @param k number of available colors
   * @return the number of achiral necklaces
   */
  public static Z achiral(final int n, final long k) {
    final Z colors = Z.valueOf(k);
    final Z a = colors.pow((n + 1L) / 2);
    return n == 0 ? Z.ONE : (n & 1) == 1 ? a : a.multiply(colors.add(1)).divide2();
  }

  /**
   * Count necklaces of least period <code>n</code> equivalent to their mirror image.
   * @param n number of beads
   * @param k number of available colors
   * @return the number of primitive achiral necklaces
   */
  public static Z aperiodicAchiral(final int n, final long k) {
    return Integers.SINGLETON.sumdiv(n, d -> achiral(Math.toIntExact(d), k).multiply(Functions.MOBIUS.i(n / d)));
  }

  /**
   * Count unordered pairs of distinct mirror-image necklaces.
   * @param n number of beads
   * @param k number of available colors
   * @return the number of chiral pairs
   */
  public static Z chiralPairs(final int n, final long k) {
    if (n == 0) {
      return Z.ZERO;
    }
    return NecklaceOrbits.necklaces(n, Z.valueOf(k)::pow).subtract(achiral(n, k)).divide2();
  }

  /**
   * Count bracelets on a fixed palette.
   * @param n number of beads
   * @param k number of available colors
   * @return the number of bracelets
   */
  public static Z bracelets(final int n, final long k) {
    final Z colors = Z.valueOf(k);
    return n == 0 ? Z.ONE : NecklaceOrbits.bracelets(n, colors::pow, colors.pow(n / 2 + 1), colors.pow(n / 2));
  }

  /**
   * Count bracelets using each of the given labeled colors at least once.
   * @param n number of beads
   * @param k number of colors that must occur
   * @return the number of surjectively colored bracelets
   */
  public static Z usingAll(final int n, final int k) {
    final Z factorial = Functions.FACTORIAL.z(k);
    final IntFunction<Z> onto = d -> Functions.STIRLING2.z(d, k).multiply(factorial);
    return NecklaceOrbits.bracelets(n, onto, onto.apply(n / 2 + 1), onto.apply(n / 2));
  }

  /**
   * Count bracelets with different colors on adjacent beads.
   * @param n number of beads
   * @param k number of available colors
   * @return the number of properly colored bracelets, treating a single bead as unrestricted
   */
  public static Z properBracelets(final int n, final long k) {
    if (n == 1) {
      return Z.valueOf(k);
    }
    final Z q = Z.valueOf(k - 1);
    // Only the reflections through opposite beads can fix a proper coloring.
    final Z vertex = (n & 1) == 0 ? q.pow(n / 2).multiply(k) : Z.ZERO;
    return NecklaceOrbits.bracelets(n, d -> q.pow(d).signedAdd((d & 1) == 0, q), vertex, Z.ZERO);
  }

  /**
   * Count properly colored bracelets using all given colors, with cyclic adjacency.
   * @param n number of beads
   * @param k number of colors that must occur
   * @return the bracelet count, or zero for a self-adjacent single bead
   */
  public static Z properUsingAll(final int n, final int k) {
    return n == 1 ? Z.ZERO : Integers.SINGLETON.sum(1, k,
      j -> properBracelets(n, j).multiply(Binomial.binomial(k, j)).multiply(((k - j) & 1) == 0 ? 1 : -1));
  }
}
