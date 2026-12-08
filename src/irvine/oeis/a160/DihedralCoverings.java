package irvine.oeis.a160;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a059.A059376;

/**
 * Dihedral voltage coverings of a graph of given circuit rank.
 * @author Gregory Morse
 */
final class DihedralCoverings {

  private DihedralCoverings() { }

  static Z connected(final int m, final int rank) {
    // Choose a nonempty reflection pattern. After normalizing its first
    // reflection, the rank - 1 rotation coordinates must generate C_m.
    return Z.ONE.shiftLeft(rank).subtract(1).multiply(new A059376(rank - 1).a(m)).divide(Functions.PHI.l(m));
  }

  static Z all(final int m, final int rank) {
    final A059376 rotations = new A059376(rank);
    final A059376 reflections = new A059376(rank - 1);
    Z c = Z.ZERO;
    Z d = Z.ZERO;
    for (final Z k : Jaguar.factor(m).divisors()) {
      final Z phi = Functions.PHI.z(k);
      c = c.add(rotations.a(k).divide(phi));
      d = d.add(reflections.a(k).divide(phi));
    }
    final Z total = c.add(Z.ONE.shiftLeft(rank).subtract(1).multiply(d));
    // For even m, the two order-two types coincide and D_2 has the
    // full automorphism group of the Klein four group (Kwak-Lee, Thm. 15).
    return (m & 1) == 0 ? total.subtract(Z.ONE.shiftLeft(2L * rank).subtract(1).divide(3)) : total;
  }
}
