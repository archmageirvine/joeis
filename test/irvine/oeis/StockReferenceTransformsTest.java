package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;
import junit.framework.TestCase;

/**
 * Tests for the offsets and conventions of reused sequence adapters.
 * @author Gregory Morse
 */
public class StockReferenceTransformsTest extends TestCase {

  private static void check(final Sequence seq, final int offset, final long... values) {
    assertEquals(offset, seq.getOffset());
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testDifference() {
    check(new DifferenceSequence(1, new FiniteSequence(0, FiniteSequence.FINITE, 0, 4, 9, 9)), 1, 4, 5, 0);
    check(new DifferenceSequence(0, new PrependSequence(new FiniteSequence(0, FiniteSequence.FINITE, 0, 4, 9), Z.ZERO)), 0, 0, 4, 5);
  }

  public void testSum() {
    check(new PartialSumSequence(1, new FiniteSequence(1, FiniteSequence.FINITE, -2, 0, 4, -1)), 1, -2, -2, 2, 1);
  }

  public void testRecord() {
    check(new RecordSequence(1, new FiniteSequence(2, FiniteSequence.FINITE, -2, -4, 1, 1, 5), false), 1, -2, 1, 5);
    check(new RecordPositionSequence(1, new FiniteSequence(2, FiniteSequence.FINITE, -2, -4, 1, 1, 5), 2, false), 1, 2, 4, 6);
  }

  public void testDifferenceOfSources() {
    check(new MultiTransformSequence(2, MultiTransformSequence.SUB, "",
      new FiniteSequence(0, FiniteSequence.FINITE, 1, 3, 5, 7),
      new FiniteSequence(1, FiniteSequence.FINITE, 7, 6, 5)), 2, -1, 2);
  }
}
