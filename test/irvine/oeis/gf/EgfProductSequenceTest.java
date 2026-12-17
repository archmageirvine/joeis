package irvine.oeis.gf;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test products against the generating function for distinct partitions.
 * @author Gregory Morse
 */
public class EgfProductSequenceTest extends TestCase {

  public void testDistinct() {
    final EgfProductSequence seq = new EgfProductSequence(1, "1+x");
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.valueOf(12), seq.next());
    assertEquals(Z.valueOf(48), seq.next());
    assertEquals(Z.valueOf(360), seq.next());
    assertEquals(Z.TWO, seq.a(2));
  }
}
