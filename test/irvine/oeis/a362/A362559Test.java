package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A362559Test extends TestCase {

  public void testComplement() {
    final Sequence yes = new A362559();
    final Sequence no = new A362560();
    for (int n = 1; n <= 24; ++n) {
      assertEquals(Functions.PARTITIONS.z(n), yes.next().add(no.next()));
    }
  }
}
