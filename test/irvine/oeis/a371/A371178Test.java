package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A371178Test extends TestCase {

  public void testComplement() {
    final Sequence closed = new A371178();
    final Sequence missing = new A371132();
    for (int n = 0; n <= 24; ++n) {
      assertEquals(Functions.PARTITIONS.z(n), closed.next().add(missing.next()));
    }
  }
}
