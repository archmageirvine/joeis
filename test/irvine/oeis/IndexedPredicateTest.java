package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.transform.TupleTransformSequence;
import junit.framework.TestCase;

/**
 * Test the offset and alignment of indexed predicate adapters.
 * @author Gregory Morse
 */
public class IndexedPredicateTest extends TestCase {

  public void testPositionsAndValues() {
    final Sequence source = new LambdaSequence(2, n -> Z.valueOf(3 * n - 2));
    final Sequence positions = new FilterPositionSequence(1, 2, source, FilterSequence.ODD);
    assertEquals(Z.THREE, positions.next());
    assertEquals(Z.FIVE, positions.next());
    final Sequence values = new FilterSequence(1,
      new LambdaSequence(2, n -> Z.valueOf(3 * n - 2)), FilterSequence.ODD);
    assertEquals(Z.SEVEN, values.next());
    assertEquals(Z.valueOf(13), values.next());
  }

  public void testShiftedComparison() {
    final Sequence left = new LambdaSequence(0, n -> Z.valueOf(n % 3));
    final Sequence right = new LambdaSequence(1, n -> Z.valueOf(n % 2));
    final Sequence diff = new TupleTransformSequence(0, TupleTransformSequence.DEC, "", left, right);
    final Sequence positions = new FilterPositionSequence(1, 0, diff, FilterSequence.ZERO);
    assertEquals(Z.THREE, positions.next());
    assertEquals(Z.FOUR, positions.next());
    assertEquals(Z.NINE, positions.next());
  }

  public void testFixedPoints() {
    final Sequence fixed = new FixedPointPositionSequence(1,
      new LambdaSequence(2, n -> Z.valueOf(n % 2 == 0 ? n : n + 1)));
    assertEquals(Z.TWO, fixed.next());
    assertEquals(Z.FOUR, fixed.next());
  }
}
