package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A285522 Array read by antidiagonals: T(m,n) = number of circulant digraphs up to Cayley isomorphism on n vertices with edges colored according to step value using a maximum of m-1 colors.
 * @author Gregory Morse
 */
public class A285522 extends LambdaArray {

  private static Z count(final int m, final int n, final boolean shifts) {
    final int translations = shifts ? n : 1;
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      if (Functions.GCD.i(k, n) == 1) {
        for (int t = 0; t < translations; ++t) {
          final boolean[] seen = new boolean[n];
          int cycles = 0;
          // For digraphs the zero step is excluded.
          for (int i = shifts ? 0 : 1; i < n; ++i) {
            if (!seen[i]) {
              ++cycles;
              int j = i;
              do {
                seen[j] = true;
                j = (int) (((long) j * k + t) % n);
              } while (j != i);
            }
          }
          sum = sum.add(Z.valueOf(m).pow(cycles));
        }
      }
    }
    return sum.divide(translations).divide(Functions.PHI.l(n));
  }

  /**
   * Construct an array.
   * @param shifts include translations of the indices
   */
  protected A285522(final boolean shifts) {
    super(1, 1, 1, -1, (m, n) -> count(m, n, shifts));
  }

  /** Construct the sequence. */
  public A285522() {
    this(false);
  }
}
