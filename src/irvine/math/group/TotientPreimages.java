package irvine.math.group;

import java.util.TreeSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;

/**
 * Invert the iterated totient on all or only the cyclic unit groups.
 * @author Gregory Morse
 */
public final class TotientPreimages {

  private TotientPreimages() {
  }

  /**
   * Test whether the group of units modulo a positive integer is cyclic.
   * @param n modulus
   * @return true if the group is cyclic
   */
  public static boolean hasGenerator(final Z n) {
    if (n.compareTo(Z.FOUR) <= 0) {
      return n.signum() > 0;
    }
    return n.isOdd() ? Predicates.PRIME_POWER.is(n) : n.testBit(1) && Predicates.PRIME_POWER.is(n.divide2());
  }

  /**
   * Find the positive integers with a given positive number of primitive roots.
   * @param n number of roots
   * @return moduli with exactly that many roots
   */
  public static TreeSet<Z> withGeneratorCount(final Z n) {
    final TreeSet<Z> result = new TreeSet<>();
    for (final Z m : InverseEuler.inversePhi(n)) {
      for (final Z k : InverseEuler.inversePhi(m)) {
        if (hasGenerator(k)) {
          result.add(k);
        }
      }
    }
    return result;
  }

  /**
   * Test whether a positive integer is the totient of a totient.
   * @param n value
   * @return true if in the image of the iterated totient
   */
  public static boolean isDoubleTotient(final Z n) {
    for (final Z m : InverseEuler.inversePhi(n)) {
      if (!InverseEuler.inversePhi(m).isEmpty()) {
        return true;
      }
    }
    return false;
  }

  /**
   * Count the positive integers whose iterated totient is a specified value.
   * @param n value of the iterated totient
   * @return number of preimages
   */
  public static Z doubleTotientCount(final Z n) {
    long count = 0;
    for (final Z m : InverseEuler.inversePhi(n)) {
      // These preimages belong to disjoint fibers of the inner totient.
      count += InverseEuler.inversePhi(m).size();
    }
    return Z.valueOf(count);
  }
}
