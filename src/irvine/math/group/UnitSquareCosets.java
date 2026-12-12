package irvine.math.group;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Minimal representatives of the cosets of the squares in a unit group.
 * @author Gregory Morse
 */
public final class UnitSquareCosets {

  private UnitSquareCosets() {
  }

  /**
   * Determine the smallest nonnegative representative of each square coset.
   * @param modulus positive modulus
   * @return representatives in increasing order
   */
  public static List<Z> representatives(final Z modulus) {
    if (modulus.isOne()) {
      return List.of(Z.ZERO);
    }
    final FactorSequence fs = Jaguar.factor(modulus);
    final Z[] primes = fs.toZArray();
    final int twos = fs.getExponent(Z.TWO);
    final int rank = primes.length - (twos > 0 ? 1 : 0) + Math.max(0, Math.min(3, twos) - 1);
    final Z count = Z.ONE.shiftLeft(rank);
    final Set<Z> seen = new HashSet<>();
    final List<Z> representatives = new ArrayList<>();
    for (Z k = Z.ONE; count.compareTo(Z.valueOf(seen.size())) > 0; k = k.add(1)) {
      if (twos > 0 && k.isEven()) {
        continue;
      }
      Z code = twos > 2 ? Z.valueOf(k.mod(8) / 2) : twos == 2 ? Z.valueOf(k.mod(4) / 2) : Z.ZERO;
      boolean unit = true;
      for (final Z p : primes) {
        if (!Z.TWO.equals(p)) {
          final int j = Functions.JACOBI.i(k, p);
          if (j == 0) {
            unit = false;
            break;
          }
          code = code.shiftLeft(1);
          if (j < 0) {
            code = code.add(1);
          }
        }
      }
      if (unit && seen.add(code)) {
        representatives.add(k);
      }
    }
    return representatives;
  }
}
