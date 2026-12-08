package irvine.oeis.a133;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A133500 The powertrain or power train map: Powertrain(n): if abcd... is the decimal expansion of a number n, then the powertrain of n is the number n' = a^b*c^d* ..., which ends in an exponent or a base according as the number of digits is even or odd. a(0) = 0 by convention.
 * @author Gregory Morse
 */
public class A133500 extends Sequence0 {

  private static final Z[][] POWERS = new Z[10][10];
  static {
    for (int d = 0; d < POWERS.length; ++d) {
      for (int e = 0; e < POWERS[d].length; ++e) {
        POWERS[d][e] = Z.valueOf(d).pow(e);
      }
    }
  }

  private Z mN = Z.NEG_ONE;

  /**
   * Multiply the digit pairs interpreted as base and exponent.
   * @param n a nonnegative integer
   * @return the powertrain of n
   */
  public static Z powertrain(final Z n) {
    final String digits = n.toString();
    Z product = Z.ONE;
    for (int k = 0; k + 1 < digits.length(); k += 2) {
      product = product.multiply(POWERS[digits.charAt(k) - '0'][digits.charAt(k + 1) - '0']);
    }
    return (digits.length() & 1) == 0 ? product : product.multiply(digits.charAt(digits.length() - 1) - '0');
  }

  /**
   * Visit distinct terms of the powertrain trajectory.
   * @param start starting point
   * @return the distinct terms in order of first occurrence
   */
  public static List<Z> orbit(final Z start) {
    final Set<Z> seen = new LinkedHashSet<>();
    Z n = start;
    while (seen.add(n)) {
      n = powertrain(n);
    }
    return new ArrayList<>(seen);
  }

  /**
   * Find the eventual fixed point, if the orbit terminates in one.
   * @param start starting point
   * @return the eventual fixed point or -1 for a nontrivial cycle
   */
  public static Z fixedPoint(final Z start) {
    final List<Z> path = orbit(start);
    final Z last = path.get(path.size() - 1);
    return last.equals(powertrain(last)) ? last : Z.NEG_ONE;
  }

  /**
   * Count steps until a fixed point is first reached.
   * @param start starting point
   * @return the number of steps
   */
  public static int steps(final Z start) {
    final List<Z> path = orbit(start);
    final Z last = path.get(path.size() - 1);
    if (!last.equals(powertrain(last))) {
      throw new ArithmeticException("Powertrain orbit does not converge");
    }
    return path.size() - 1;
  }

  /**
   * Find the maximum over the entire trajectory, including the start.
   * @param n starting point
   * @return the trajectory maximum
   */
  public static Z highPoint(final long n) {
    return Collections.max(orbit(Z.valueOf(n)));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return powertrain(mN);
  }
}
