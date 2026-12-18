package irvine.oeis.a056;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A056063 Coefficients in power series of autocorrelation function of a spin s=1/2 particle in Heisenberg chain at infinite temperature.
 * @author Sean A. Irvine
 */
public class A056063 extends Sequence0 {

  // Pauli matrices: 0=I, 1=X, 2=Y, 3=Z.
  private static final int[][] PRODUCT = new int[4][4];
  private static final int[][] PHASE = new int[4][4];

  static {
    for (int a = 0; a < 4; ++a) {
      for (int b = 0; b < 4; ++b) {
        if (a == 0) {
          PRODUCT[a][b] = b;
        } else if (b == 0) {
          PRODUCT[a][b] = a;
        } else if (a == b) {
          PRODUCT[a][b] = 0;
        } else if ((a == 1 && b == 2) || (a == 2 && b == 3) || (a == 3 && b == 1)) {
          PRODUCT[a][b] = a == 1 ? 3 : a == 2 ? 1 : 2;
          PHASE[a][b] = 1;
        } else {
          PRODUCT[a][b] = b == 1 ? 3 : b == 2 ? 1 : 2;
          PHASE[a][b] = 3;
        }
      }
    }
  }

  // Encode a lattice position into a nonnegative slot.
  // This zigzag encoding accommodates negative positions.
  private static int zigzag(final int p) {
    return p >= 0 ? 2 * p : -2 * p - 1;
  }

  private static int unzigzag(final int p) {
    return (p & 1) == 0 ? p / 2 : -(p / 2) - 1;
  }

  // Extract the Pauli label at a particular lattice position.
  private static int get(final Z key, final int p) {
    return key.shiftRight(2L * zigzag(p)).intValue() & 3;
  }

  // Replace the Pauli label at a particular position.
  private static Z set(final Z key, final int p, final int value) {
    final int shift = 2 * zigzag(p);
    final Z mask = Z.THREE.shiftLeft(shift);
    return key.andNot(mask).or(Z.valueOf(value).shiftLeft(shift));
  }

  // Add a coefficient to the map, deleting zero coefficients.
  private static void add(final Map<Z, Z> map, final Z key, final Z value) {
    final Z old = map.get(key);
    final Z sum = old == null ? value : old.add(value);
    if (sum.signum() == 0) {
      map.remove(key);
    } else {
      map.put(key, sum);
    }
  }

  // Compute the next iterated commutator.
  // The common factor -iJ is omitted.
  private static Map<Z, Z> commutator(
    final Map<Z, Z> current) {
    final Map<Z, Z> next = new HashMap<>();
    for (final Map.Entry<Z, Z> entry : current.entrySet()) {
      final Z key = entry.getKey();
      final Z coefficient = entry.getValue();
      // Find all occupied lattice sites.
      final Set<Integer> sites = new HashSet<>();
      Z bits = key;
      while (bits.signum() != 0) {
        final int bit = bits.getLowestSetBit();
        final int slot = bit >>> 1;
        sites.add(unzigzag(slot));
        // Clear both bits belonging to this Pauli label.
        bits = bits.clearBit(2 * slot).clearBit(2 * slot + 1);
      }

      // Only bonds touching occupied sites can contribute.
      final Set<Long> bonds = new HashSet<>();
      for (final int p : sites) {
        bonds.add((((long) p - 1) << 32) | (p & 0xffffffffL));
        bonds.add((((long) p) << 32) | ((p + 1L) & 0xffffffffL));
      }

      for (final long bond : bonds) {
        final int i = (int) (bond >> 32);
        final int j = (int) bond;
        final int p = get(key, i);
        final int q = get(key, j);
        for (int a = 1; a <= 3; ++a) {
          // (sigma_a sigma_p) (sigma_a sigma_q)
          final int r = PRODUCT[a][p];
          final int s = PRODUCT[a][q];
          final int phase = (PHASE[a][p] + PHASE[a][q]) & 3;
          // (sigma_p sigma_a) (sigma_q sigma_a)
          final int reversePhase = (PHASE[p][a] + PHASE[q][a]) & 3;
          if (phase == reversePhase) {
            continue;
          }
          // The commutator is either +2i or -2i times the resulting Pauli string.
          final int sign = phase == 1 ? 1 : -1;
          Z newKey = set(key, i, r);
          newKey = set(newKey, j, s);
          add(next, newKey, sign == 1 ? coefficient : coefficient.negate());
        }
      }
    }
    return next;
  }

  // Current commutator, with its common factor (-iJ)^k removed.
  private Map<Z, Z> mTerms = new HashMap<>();

  {
    // Initial operator S_0^z = sigma_0^z / 2.
    // We use twice the Pauli-string coefficient.
    mTerms.put(Z.THREE, Z.ONE);
  }

  @Override
  public Z next() {
    // M_(2k)(0) = sum of squares of the integer coefficients.
    Z sum = Z.ZERO;
    for (final Z coefficient : mTerms.values()) {
      sum = sum.add(coefficient.multiply(coefficient));
    }
    mTerms = commutator(mTerms);
    return sum;
  }
}
