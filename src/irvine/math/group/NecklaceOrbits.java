package irvine.math.group;

import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Burnside averages for cyclic words with rotation-invariant constraints.
 * @author Gregory Morse
 */
public final class NecklaceOrbits {

  private NecklaceOrbits() {
  }

  /**
   * Count orbits under rotations.
   * @param n number of beads
   * @param cycles number of allowed words formed by repeating a block of the specified length
   * @return orbit count
   */
  public static Z necklaces(final int n, final IntFunction<Z> cycles) {
    return rotations(n, cycles).divide(n);
  }

  /**
   * Count orbits under rotations and reflections.
   * @param n number of beads
   * @param cycles number of allowed words formed by repeating a block of the specified length
   * @param vertex number of allowed words fixed by <code>i -&gt; -i</code>
   * @param edge number of allowed words fixed by <code>i -&gt; 1-i</code>
   * @return orbit count
   */
  public static Z bracelets(final int n, final IntFunction<Z> cycles, final Z vertex, final Z edge) {
    final Z reflections = (n & 1) == 1 ? vertex.multiply(n) : vertex.add(edge).multiply(n / 2);
    return rotations(n, cycles).add(reflections).divide(2L * n);
  }

  private static Z rotations(final int n, final IntFunction<Z> cycles) {
    return Integers.SINGLETON.sumdiv(n, d -> Functions.PHI.z(n / d).multiply(cycles.apply(Math.toIntExact(d))));
  }
}
