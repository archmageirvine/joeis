package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a003.A003309;
import irvine.oeis.a254.A254100;
import junit.framework.TestCase;

/**
 * Tests for ludic row differences.
 * @author Gregory Morse
 */
public class A256482Test extends TestCase {

  public void testPublishedIdentity() {
    final Sequence pivots = new A003309().skip(1);
    final Sequence post = new A254100();
    final Sequence gap = new A256482();
    final Sequence half = new A256483();
    for (int n = 1; n <= 30; ++n) {
      final Z expected = post.next().subtract(pivots.next());
      assertEquals(expected, gap.next());
      assertEquals(expected, half.next().multiply2());
    }
  }
}
