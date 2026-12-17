package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.WreckerBall.Mode;
import irvine.oeis.a228.A228474;
import junit.framework.TestCase;

/**
 * Test the walk against the original step counter.
 * @author Gregory Morse
 */
public class WreckerBallTest extends TestCase {

  public void testSteps() {
    final Sequence left = new WreckerBall(Mode.LEFT);
    final Sequence right = new WreckerBall(Mode.RIGHT);
    final Sequence ref = new A228474();
    for (int n = 0; n <= 12; ++n) {
      assertEquals(ref.next(), left.next().add(right.next()));
    }
  }

  public void testRevisits() {
    final Sequence away = new WreckerBall(Mode.AWAY);
    final Sequence repeat = new WreckerBall(Mode.REVISITS);
    away.skip(2);
    repeat.skip(2);
    assertEquals(Z.ONE, away.next());
    assertEquals(Z.ZERO, repeat.next());
    repeat.skip(4);
    assertEquals(Z.valueOf(83), repeat.next());
  }
}
