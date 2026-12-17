package irvine.oeis.a054;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A054560 Number of labeled pure 2-complexes on n nodes (0-simplexes) with 5 2-simplexes and 11 1-simplexes.
 * @author Georg Fischer, Gregory Morse
 */
public class A054560 extends LambdaSequence {

  private static final long[][] COUNTS = new long[16][16];

  private static final long[][] CHOOSE = new long[16][16];

  // Order the five triangles and number vertices in order of first use.
  // If a triangle introduces r vertices, choose their labels among the
  // enlarged support. Their order within this triangle is immaterial.
  private static void count(final int[] triangles, final int[] edges, final int depth, final int used, final int pairs, final long weight) {
    if (depth == triangles.length) {
      COUNTS[pairs][used] += weight;
      return;
    }
    for (int i = 0; i <= used; ++i) {
      for (int j = i + 1; j <= Math.max(used, i + 1); ++j) {
        for (int k = j + 1; k <= Math.max(used, j + 1); ++k) {
          final int size = Math.max(used, k + 1);
          final int triple = (1 << i) | (1 << j) | (1 << k);
          boolean duplicate = false;
          for (int h = 0; h < depth; ++h) {
            if (triangles[h] == triple) {
              duplicate = true;
              break;
            }
          }
          if (!duplicate) {
            triangles[depth] = triple;
            final int a = edges[i];
            final int b = edges[j];
            edges[i] |= (1 << j) | (1 << k);
            edges[j] |= 1 << k;
            final int added = Integer.bitCount(a ^ edges[i]) + Integer.bitCount(b ^ edges[j]);
            count(triangles, edges, depth + 1, size, pairs + added, weight * CHOOSE[size][used]);
            edges[i] = a;
            edges[j] = b;
          }
        }
      }
    }
  }

  static {
    for (int n = 0; n <= 15; ++n) {
      for (int k = 0; k <= n; ++k) {
        CHOOSE[n][k] = Binomial.binomial(n, k).longValueExact();
      }
    }
    count(new int[5], new int[15], 0, 0, 0, 1);
  }

  protected A054560(final int pairs) {
    super(6, n -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= Math.min(n, 15); ++k) {
        sum = sum.add(Binomial.binomial(n, k).multiply(COUNTS[pairs][k]));
      }
      return sum.divide(120); // Forget the order of the five triangles.
    });
  }

  /** Construct the sequence. */
  public A054560() {
    this(11);
  }
}
