package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A381776 Empty polygon numbers: a(n) is the smallest number of points in the plane (with no three of them collinear) such that an empty convex n-gon cannot be avoided.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A381776 extends FiniteSequence {

  // Overmars' set29_small1 (EuroGIGA PoSeZo, n29_c1_no_convex_6_hole),
  // reordered so that prefixes also witness the smaller cases.
  private static final int[][] POINTS = {
    {450, 498}, {496, 579}, {754, 697}, {22, 531}, {453, 542},
    {426, 526}, {446, 565}, {458, 526}, {449, 518}, {436, 535},
    {434, 552}, {410, 539}, {392, 575}, {416, 550}, {366, 552},
    {489, 537}, {374, 525}, {492, 502}, {396, 613}, {306, 592},
    {371, 487}, {552, 502}, {310, 531}, {516, 467}, {16, 743},
    {777, 194}, {1, 1260}, {1259, 320}, {37, 0}
  };

  // Closed half-plane on the left of each directed line.
  private static int[][] halfPlanes() {
    final int[][] left = new int[POINTS.length][POINTS.length];
    for (int i = 0; i < POINTS.length; ++i) {
      final int[] a = POINTS[i];
      for (int j = 0; j < POINTS.length; ++j) {
        final int[] b = POINTS[j];
        for (int k = 0; k < POINTS.length; ++k) {
          final int[] c = POINTS[k];
          final int det = (b[0] - a[0]) * (c[1] - a[1]) - (c[0] - a[0]) * (b[1] - a[1]);
          if (det == 0 && i != j && i != k && j != k) {
            throw new IllegalStateException();
          }
          if (det >= 0) {
            left[i][j] |= 1 << k;
          }
        }
      }
    }
    return left;
  }

  private static boolean isHole(final int[][] left, final int set, final int vertices) {
    int inside = set & ~vertices;
    // Each vertex must have an outgoing hull edge. The intersection of
    // the corresponding half-planes must contain no further point.
    for (int a = vertices; a != 0; a &= a - 1) {
      final int i = Integer.numberOfTrailingZeros(a);
      int edge = 0;
      for (int b = vertices ^ (1 << i); b != 0; b &= b - 1) {
        final int side = left[i][Integer.numberOfTrailingZeros(b)];
        if ((vertices & ~side) == 0) {
          edge = side;
          break;
        }
      }
      if (edge == 0) {
        return false;
      }
      inside &= edge;
    }
    return inside == 0;
  }

  private static boolean hasHole(final int[][] left, final int set, final int vertices, final int available, final int n) {
    if (n == 0) {
      return isHole(left, set, vertices);
    }
    for (int a = available; Integer.bitCount(a) >= n; a &= a - 1) {
      if (hasHole(left, set, vertices | Integer.lowestOneBit(a), a & (a - 1), n - 1)) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A381776() {
    super(3, FINITE, new Z[0]);
    // Compute lower bounds. Matching upper bounds are classical for n <= 4,
    // due to Harborth for n = 5, and Heule and Scheucher for n = 6.
    // Horton proved that no finite bound exists for n >= 7.
    final int[][] left = halfPlanes();
    for (int n = 3; n <= 6; ++n) {
      int set = (1 << POINTS.length) - 1;
      while (hasHole(left, set, 0, set, n)) {
        set >>>= 1;
      }
      add(Z.valueOf(Integer.bitCount(set) + 1));
    }
  }
}
