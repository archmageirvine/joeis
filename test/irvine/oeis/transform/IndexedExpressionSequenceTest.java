package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;
import junit.framework.TestCase;

/**
 * Tests for indexed expressions with skipped terms and translated indices.
 * @author Gregory Morse
 */
public class IndexedExpressionSequenceTest extends TestCase {

  public void testAffineSubsampling() {
    final Sequence seq = new IndexedExpressionSequence(2,
      (n, s) -> s[0].a(3 * n - 2).subtract(s[1].a(n + 1)),
      IndexedExpressionSequence.source(1, new LambdaSequence(1, k -> Z.valueOf(k).square())),
      IndexedExpressionSequence.source(2, new LambdaSequence(2, Z::valueOf)));
    for (long n = 2; n < 20; ++n) {
      assertEquals(Z.valueOf((3 * n - 2) * (3 * n - 2) - n - 1), seq.next());
    }
  }

  public void testReusesOverlappingReads() {
    final MemorySequence original = new MemorySequence(-2) {
      private long mN = -2;

      @Override
      protected Z computeNext() {
        return Z.valueOf(mN++).square();
      }
    };
    final Sequence seq = new IndexedExpressionSequence(0,
      (n, s) -> s[0].a(n + 1).subtract(s[0].a(n - 1)),
      IndexedExpressionSequence.source(-2, original));
    for (long n = 0; n < 20; ++n) {
      assertEquals(Z.valueOf(4 * n), seq.next());
    }
    assertEquals(23, original.size());
  }

  public void testRejectOffsetMismatch() {
    try {
      IndexedExpressionSequence.source(0, new LambdaSequence(1, Z::valueOf));
      fail();
    } catch (final IllegalArgumentException expected) {
      assertEquals("Unexpected source offset", expected.getMessage());
    }
  }
}
