package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SymmetricFunctionTransition.Basis;
import junit.framework.TestCase;

/**
 * Test the symmetric function basis changes.
 * @author Gregory Morse
 */
public class SymmetricFunctionTransitionTest extends TestCase {

  private Z[][] read(final Sequence sequence, final int size) {
    final Z[][] result = new Z[size][size];
    for (final Z[] row : result) {
      for (int j = 0; j < size; ++j) {
        row[j] = sequence.next();
      }
    }
    return result;
  }

  public void testInverse() {
    for (final Basis basis : Basis.values()) {
      if (basis != Basis.POWER) {
        final Sequence forward = new SymmetricFunctionTransition(Basis.SCHUR, basis, false);
        final Sequence backward = new SymmetricFunctionTransition(basis, Basis.SCHUR, false);
        for (final int n : new int[] {1, 2, 3, 5, 7, 11}) {
          final Z[][] a = read(forward, n);
          final Z[][] b = read(backward, n);
          for (int j = 0; j < n; ++j) {
            for (int k = 0; k < n; ++k) {
              Z sum = Z.ZERO;
              for (int i = 0; i < n; ++i) {
                sum = sum.add(a[j][i].multiply(b[i][k]));
              }
              assertEquals(j == k ? Z.ONE : Z.ZERO, sum);
            }
          }
        }
      }
    }
  }

  public void testCharacters() {
    final Sequence s = new SymmetricFunctionTransition(Basis.POWER, Basis.SCHUR, false);
    read(s, 1);
    read(s, 2);
    // S3 in cycle type order (3), (2,1), (1,1,1).
    for (final int c : new int[] {1, -1, 1, 1, 0, -1, 1, 2, 1}) {
      assertEquals(Z.valueOf(c), s.next());
    }
  }
}
