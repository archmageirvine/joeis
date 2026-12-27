package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A271876 Numbers n such that 3^n is not of the form x^3 + y^3 + z^3 where x, y, z &gt; 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A271876 extends FiniteSequence {

  private static long cube(final int n) {
    return (long) n * n * n;
  }

  private static boolean representable(final long target, final int terms, final int limit, final int gap) {
    if (terms > 3) {
      for (int x = limit; x > 0 && terms * cube(x) >= target; --x) {
        if (cube(x) < target && representable(target - cube(x), terms - 1, x - gap, gap)) {
          return true;
        }
      }
      return false;
    }
    // A sum congruent to +/-3 mod 9 requires all three cubes to be
    // congruent to +/-1, respectively. Their roots are then fixed mod 3.
    final int mod = (int) (target % 9);
    final int step = mod == 3 || mod == 6 ? 3 : 1;
    final int first = step == 1 ? 1 : mod / 3;
    for (int x = limit - Math.floorMod(limit - first, step); x > 0 && 3 * cube(x) >= target; x -= step) {
      final long rest = target - cube(x);
      int y = x - gap * step;
      int z = first;
      while (z + gap <= y) {
        final long sum = cube(y) + cube(z);
        if (sum == rest) {
          return true;
        }
        if (sum < rest) {
          z += step;
        } else {
          y -= step;
        }
      }
    }
    return false;
  }

  /**
   * Exponents n for which the target is not a sum of positive cubes.
   * @param base base
   * @param factor target multiplier of base^n
   * @param terms number of cubes
   * @param distinct require distinct cubes
   */
  protected A271876(final int base, final int factor, final int terms, final boolean distinct) {
    super(1, FINITE, new Z[0]);
    // Scaling the roots by base propagates any success from n to n+3.
    final boolean[] solved = new boolean[3];
    long target = factor;
    for (int n = 0; !solved[0] || !solved[1] || !solved[2]; ++n) {
      if (!solved[n % 3]) {
        final int limit = (int) Math.cbrt(target) + 1;
        if (representable(target, terms, limit, distinct ? 1 : 0)) {
          solved[n % 3] = true;
        } else {
          add(Z.valueOf(n));
        }
      }
      target = Math.multiplyExact(target, base);
    }
  }

  /** Construct the sequence. */
  public A271876() {
    this(3, 1, 3, false);
  }
}
