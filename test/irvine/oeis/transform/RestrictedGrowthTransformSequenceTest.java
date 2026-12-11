package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;
import junit.framework.TestCase;

public class RestrictedGrowthTransformSequenceTest extends TestCase {

  public void testPairs() {
    final Sequence seq = new RestrictedGrowthTransformSequence(0,
      new FiniteSequence(0, FiniteSequence.FINITE, -2, 1, -2, 1, -2, 2),
      new FiniteSequence(0, FiniteSequence.FINITE, 3, 5, 3, 3, 5, 3));
    for (final long expected : new long[] {1, 2, 1, 3, 4, 5}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testIndexMapping() {
    final MemorySequence outer = MemorySequence.cache(1, new FiniteSequence(1, FiniteSequence.FINITE, 12, 14, 14, 12));
    final Sequence inner = new FiniteSequence(1, FiniteSequence.FINITE, 3, 1, 2, 4, 1, 3);
    final Sequence seq = new RestrictedGrowthTransformSequence(1, new SimpleTransformSequence(1, inner, outer::a));
    for (final long expected : new long[] {1, 2, 1, 2, 2, 1}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}
