package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Element orders in small projective groups by eigenvalue type.
 * @author Gregory Morse
 */
public final class ProjectiveGroupOrders {

  private ProjectiveGroupOrders() { }

  private static void add(final List<Z> counts, final int order, final long size) {
    while (counts.size() < order) {
      counts.add(Z.ZERO);
    }
    counts.set(order - 1, counts.get(order - 1).add(size));
  }

  /**
   * Count elements of PSL(2,q) in order starting at one.
   * @param q field size
   * @return counts through the largest order present
   */
  public static List<Z> psl2(final int q) {
    final List<Z> counts = new ArrayList<>();
    add(counts, 1, 1);
    add(counts, Functions.LPF.i(q), (long) q * q - 1);
    // Each nonidentity semisimple element lies in a unique split or nonsplit torus.
    for (final int sign : new int[] {-1, 1}) {
      final int torus = (q + sign) / Functions.GCD.i(2, q - 1);
      for (int k = 1; k < torus; ++k) {
        add(counts, torus / Functions.GCD.i(torus, k), (long) q * (q - sign) / 2);
      }
    }
    return counts;
  }

  /**
   * Count elements of PSU(3,q) in order starting at one.
   * @param q field size
   * @return counts through the largest order present
   */
  public static List<Z> psu3(final int q) {
    final List<Z> counts = new ArrayList<>();
    final int p = Functions.LPF.i(q);
    final int h = q + 1;
    final int center = Functions.GCD.i(3, h);
    final int square = Math.multiplyExact(q, q);
    final int cyclotomic = square - q + 1;
    final long cube = (long) q * square;
    final long size = Math.multiplyExact(cube * (square - 1), cube + 1);
    // Scalar semisimple part. Jordan blocks of size three have order four in characteristic two.
    final long transvections = (q - 1) * (cube + 1);
    add(counts, 1, 1);
    add(counts, p, transvections);
    add(counts, p == 2 ? 4 : p, cube * cube - 1 - transvections);
    // Eigenvalues t,t,t^(-2), with either unipotent type on the repeated eigenspace.
    final long planes = (long) square * cyclotomic;
    for (int k = 1; k < h / center; ++k) {
      final int order = h / center / Functions.GCD.i(h / center, k);
      add(counts, order, planes);
      add(counts, order * p, planes * (square - 1));
    }
    // Three distinct norm-one eigenvalues. Quotient by simultaneous scalar translation.
    final int step = h / center;
    for (int a = 0; a < step; ++a) {
      for (int b = 0; b < h; ++b) {
        final int c = (2 * h - a - b) % h;
        if (a != b && b != c && c != a) {
          final int order = h / Functions.GCD.i(h, Functions.GCD.i(Math.abs(a - b), Math.abs(a - c)));
          add(counts, order, size / h / h / 6);
        }
      }
    }
    // A Frobenius pair t,t^(-q) and t^(q-1); omit norm-one t.
    for (int k = 1; k < (square - 1) / center; ++k) {
      if (k % (q - 1) != 0) {
        final int order = (square - 1) / center / Functions.GCD.i((square - 1) / center, k);
        add(counts, order, size / (square - 1) / 2);
      }
    }
    // A single orbit of length three; each torus has three conjugate choices of generator image.
    for (int k = 1; k < cyclotomic / center; ++k) {
      final int order = cyclotomic / center / Functions.GCD.i(cyclotomic / center, k);
      add(counts, order, size / cyclotomic / 3);
    }
    return counts;
  }
}
