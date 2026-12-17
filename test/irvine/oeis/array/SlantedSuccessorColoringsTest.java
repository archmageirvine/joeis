package irvine.oeis.array;

import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Compares the relative and absolute color encodings.
 * @author Gregory Morse
 */
public class SlantedSuccessorColoringsTest extends TestCase {

  public void testStrip() {
    for (int w = 3; w <= 5; ++w) {
      for (int q = 2; q <= 5; ++q) {
        for (final boolean vertical : new boolean[] {false, true}) {
          final Sequence a = new NeighborColorings(w, q, !vertical, vertical, true, true);
          final Sequence b = new SlantedSuccessorColorings(w, q, vertical);
          for (int h = 1; h <= 6; ++h) {
            assertEquals(a.next(), b.next());
          }
        }
      }
    }
  }
}
