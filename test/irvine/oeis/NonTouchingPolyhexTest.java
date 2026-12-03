package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests placements and orientation normalization on triangular boards.
 * @author Gregory Morse
 */
public class NonTouchingPolyhexTest extends TestCase {

  public void testSmallTriangles() {
    final Sequence seq = new NonTouchingPolyhexSequence(1, "0,0 1,0 1,1");
    // A separate independent-set count of the placement conflict graph.
    for (final long expected : new long[] {1, 2, 5, 10, 39}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testStraightTrihex() {
    final Sequence seq = new NonTouchingPolyhexSequence(1, "0,0 1,0 2,0");
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.FOUR, seq.next());
  }

  public void testReflectedAndTranslated() {
    final Sequence seq = new NonTouchingPolyhexSequence(1, "0,0 1,0 1,1 2,2");
    final Sequence image = new NonTouchingPolyhexSequence(1, "5,-2 5,-1 6,-1 7,0");
    for (int n = 1; n <= 7; ++n) {
      assertEquals(seq.next(), image.next());
    }
  }
}
