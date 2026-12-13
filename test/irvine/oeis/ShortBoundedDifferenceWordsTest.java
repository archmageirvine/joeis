package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the interval count with the bounded-difference transfer.
 * @author Gregory Morse
 */
public class ShortBoundedDifferenceWordsTest extends TestCase {

  public void testShortWords() {
    for (int length = 2; length <= 7; ++length) {
      for (int order = 1; order < Math.min(5, length); ++order) {
        final Sequence seq = new ShortBoundedDifferenceWords(length, order);
        final BoundedDifferenceWords transfer = new BoundedDifferenceWords(order);
        for (int bound = 1; bound <= 4; ++bound) {
          final Z count = transfer.matrixElement(length, bound);
          assertEquals(count, seq.next());
        }
      }
    }
  }
}
