package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 *
 * @author Sean A. Irvine
 */
public class FiniteSequenceTest extends TestCase {

  public void testFiniteSequence() {
    final FiniteSequence s = new FiniteSequence(42, 10);
    assertEquals(42, s.next().intValue());
    assertEquals(10, s.next().intValue());
    assertNull(s.next());
  }

  public void testCollectionOffset() {
    final FiniteSequence s = new FiniteSequence(3, FiniteSequence.FINITE, Arrays.asList(Z.TWO, Z.THREE));
    assertEquals(s.next(), s.a(3));
    assertEquals(s.next(), s.a(Z.FOUR));
    assertNull(s.next());
  }
}
