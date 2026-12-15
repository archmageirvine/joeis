package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence.Family;
import irvine.oeis.BinarySetSystemSequence.Relation;
import junit.framework.TestCase;

/**
 * Check BII ordering and the two edge-deletion conventions.
 * @author Gregory Morse
 */
public class BinarySetSystemSequenceTest extends TestCase {

  public void testOrder() {
    for (final Relation r : Relation.values()) {
      final Sequence seq = new BinarySetSystemSequence(r, s -> true);
      for (int n = 0; n < 1024; ++n) {
        boolean ok = true;
        for (int a = 1; a <= 10; ++a) {
          for (int b = 1; b < a; ++b) {
            if ((n & (1 << (a - 1))) != 0 && (n & (1 << (b - 1))) != 0) {
              final boolean subset = (a | b) == a;
              if ((r == Relation.DISJOINT && (a & b) != 0) || (r == Relation.CHAIN && !subset) || (r == Relation.ANTICHAIN && subset)) {
                ok = false;
              }
            }
          }
        }
        if (ok) {
          assertEquals(Z.valueOf(n), seq.next());
        }
      }
    }
  }

  public void testPath() {
    // The edges have masks 3 and 6.
    final Family f = new Family(Z.valueOf(36));
    assertEquals(2, f.size());
    assertEquals(3, f.vertices());
    assertEquals(1, f.cutConnectivity());
    assertEquals(2, f.edgeConnectivity());
    assertEquals(1, f.spanningConnectivity());
    assertEquals(Z.THREE, f.representatives());
    assertEquals(Z.FOUR, f.representativeMultisets());
    assertTrue(f.forest());
  }

  public void testTriangle() {
    final Family f = new Family(Z.valueOf(52));
    assertEquals(2, f.vertexConnectivity());
    assertEquals(3, f.cutConnectivity());
    assertEquals(2, f.spanningConnectivity());
    assertEquals(Z.TWO, f.representatives());
    assertEquals(Z.ONE, f.representativeSets());
    assertTrue(f.complete());
    assertFalse(f.forest());
  }
}
