package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class SymmetricSumRepresentationsTest extends TestCase {

  public void testTriples() {
    final Sequence seq = new SymmetricSumRepresentations(0, 3, Z::square);
    final Sequence pairs = new SymmetricSumRepresentations(0, Z::square, Z::square);
    final int[] triples = new int[101];
    final int[] quadruples = new int[101];
    for (int a = 0; a <= 10; ++a) {
      for (int b = a; b <= 10; ++b) {
        for (int c = 0; c <= 10; ++c) {
          final int n = a * a + b * b + c * c;
          if (c >= b && n <= 100) {
            ++triples[n];
          }
          for (int d = c; n + d * d <= 100; ++d) {
            ++quadruples[n + d * d];
          }
        }
      }
    }
    for (int k = 0; k <= 100; ++k) {
      assertEquals(Z.valueOf(triples[k]), seq.next());
      assertEquals(Z.valueOf(quadruples[k]), pairs.next());
    }
  }
}
