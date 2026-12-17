package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test mean triple counts and antidiagonal order.
 * @author Gregory Morse
 */
public class MeanTripleArraysTest extends TestCase {

  public void testTriples() {
    final Sequence all = new MeanTripleArrays(false, 0);
    final Sequence none = new MeanTripleArrays(true, 0);
    for (int k = 1; k <= 8; ++k) {
      final long size = k + 1;
      assertEquals(Z.valueOf(size * size * size), all.next().add(none.next()));
      for (int j = 1; j < k - 1; ++j) {
        all.next();
        none.next();
      }
      if (k > 1) {
        assertEquals(Z.TWO, all.next());
        assertEquals(new MeanTripleArrays(true, k).next(), none.next());
      }
    }
  }
}
